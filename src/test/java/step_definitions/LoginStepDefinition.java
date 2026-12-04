package step_definitions;

import configurations.EnvManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Components.ConfirmationModal;
import pages.Components.NoteCardComponent;
import pages.EditNoteModal;
import pages.HomePage;
import pages.LoginPage;
import pages.WelcomePage;
import utils.GeneratorUtils;
import utils.TestContext;

public class LoginStepDefinition {
    WelcomePage welcomePage = new WelcomePage();
    LoginPage loginPage = new LoginPage();
    HomePage homePage = new HomePage();
    EditNoteModal editNoteModal = new EditNoteModal();
    NoteCardComponent noteCardComponent = new NoteCardComponent();
    ConfirmationModal confirmationModal = new ConfirmationModal();

    @When("user clicks on welcome page Login button")
    public void userClicksOnWelcomePageLoginButton() {
        Assert.assertTrue(welcomePage.clickOnLoginButton());
    }

    @When("user fills in email: {string}")
    public void userFillsInEmail(String email) {
        Assert.assertTrue(loginPage.fillInUser(email));
    }

    @When("user fills in random email")
    public void userFillsInEmail() {
        Assert.assertTrue(loginPage.fillInUser(GeneratorUtils.generateEmail()));
    }

    @When("user fills in authenticated user email")
    public void fillInAuthenticatedUser() {
        Assert.assertTrue(loginPage.fillInUser(TestContext.getUserEmail()));
    }

    @When("user fills in authenticated user password")
    public void fillInAuthenticatedUserPassword() {
        Assert.assertTrue(loginPage.fillInPassword(TestContext.getUserPassword()));
    }

    @When("user fills in password: {string}")
    public void userFillsInPassword(String password) {
        Assert.assertTrue(loginPage.fillInPassword(password));
    }

    @When("user clicks on login page login button")
    public void clickOnLoginPageLoginButton() {
        Assert.assertTrue(loginPage.clickOnLoginButton());
    }

    @When("user opens note for edit with header:{string}")
    public void clickOnCardEditButton(String headerName) {
        Assert.assertTrue(homePage.clickOnCardButtonByCardName(headerName, "Edit"));
    }

    @When("user opens API generated note for {string}")
    public void clickOnCardButton(String buttonName) {
        Assert.assertTrue(homePage.clickOnCardButtonByCardName(TestContext.get("apiNoteTitle").toString(), buttonName));
    }

    @When("note is visible in the note grid")
    public void cardIsVisibleInGrid() {
        Assert.assertTrue(homePage.isCardVisible(TestContext.get("GeneratedNoteTitle").toString()));
    }

    @And("note updated successfully")
    public void noteUpdatedSuccessfully() {
        Assert.assertTrue(homePage.isCardVisible(TestContext.get("GeneratedNoteTitle").toString()));
        Assert.assertTrue(noteCardComponent.descriptionTextUpdated(TestContext.get("GeneratedNoteDescription").toString()));
    }

    @When("user vies note with header:{string}")
    public void clickOnCardViewButton(String headerName) {
        Assert.assertTrue(homePage.clickOnCardButtonByCardName(headerName, "View"));
    }

    @When("user deletes note with header:{string}")
    public void clickOnCardDeleteButton(String headerName) {
        Assert.assertTrue(homePage.clickOnCardButtonByCardName(headerName, "Delete"));
    }

    @Then("home page is displayed")
    public void homePageIsDisplayed() {
        Assert.assertTrue(homePage.isHomePageDisplayed());
    }

    @When("user selects category:{string}")
    public void selectCategory(String value) {
        Assert.assertTrue(editNoteModal.selectCategory(value));
    }

    @And("toast message:{string} is visible")
    public void toastMessageIsVisible(String message) {

        Assert.assertTrue(loginPage.isToastMessageVisible(message), "Message is not shown on page");
    }

    @And("validation message:{string} is visible")
    public void validationMessageIsVisible(String message) {
        Assert.assertTrue(loginPage.isToastMessageVisible(message));
    }

    @When("user navigates to secure url")
    public void navigateToSecureURL() {
        Assert.assertTrue(loginPage.navigateToURL(EnvManager.get().getSecuredUrl()));
    }

    @And("user clicks on login with google button")
    public void clickOnLoginWithGoogleButton() {
        Assert.assertTrue(loginPage.clickOnLoginWithGoogleButton());
    }

    @And("user selects the first google account")
    public void selectTheFirstGoogleAccount() {
        Assert.assertTrue(loginPage.clickOnGoogleAccountLink());
    }

    @And("user clicks on forgot password link")
    public void clickOnForgotPasswordLink() {
        Assert.assertTrue(loginPage.clickOnForgotPasswordLink());
    }

    @When("user clicks on create a free account link")
    public void createAFreeAccountLink() {
        Assert.assertTrue(loginPage.clickOnCreateFreeAccountLink());
    }

    @And("click on confirmation popup {string} button")
    public void clickOnConfirmationPopupButton(String buttonName) {
        Assert.assertTrue(confirmationModal.executePopUpAction(buttonName));
    }

    @Then("note view is displayed successfully")
    public void noteViewIsDisplayed() {
        Assert.assertFalse(homePage.isViewPageButtonsDisplayed());
        Assert.assertFalse(noteCardComponent.isViewPageButtonsDisplayed());
        Assert.assertTrue(noteCardComponent.descriptionTextUpdated(TestContext.get("apiNoteDescription").toString()));
        Assert.assertTrue(noteCardComponent.titleTextUpdated(TestContext.get("apiNoteTitle").toString()));
    }

//    @And("user clicks on logout button")
//    public void clickOnLogoutButton() {
//        Assert.assertTrue(homePage.clickOnLogoutButton());
//    }
}
