package step_definitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Components.NoteCardComponent;
import pages.EditNoteModal;
import pages.HomePage;
import utils.GeneratorUtils;
import utils.NetworkAssertionUtils;
import utils.TestContext;

import java.util.Map;

public class HomeStepDefinition {
    HomePage homePage = new HomePage();
    EditNoteModal editNoteModal = new EditNoteModal();
    NoteCardComponent noteCardComponent = new NoteCardComponent();

    private final static String NOTES = "**/notes/api/notes/**";
    private final static String LOGIN = "**/notes/api/users/login**";
    private final static String REQUEST_LOGIN = "api/users/login";
    private final static String REQUEST_NOTES = "/notes";

    @When("user clicks on add note button")
    public void clickOnAddNoteButton() {
        Assert.assertTrue(homePage.clickOnAddNoteButton());
    }

    @And("user fills note title")
    public void userFillItemTitle() {
        String title = GeneratorUtils.generateTitle();
        TestContext.save("GeneratedNoteTitle", title);
        Assert.assertTrue(editNoteModal.fillTitle(title));
    }

    @And("user fills note description")
    public void userFillItemDescription() {
//      TestContext.save("titleText", GeneratorUtils.generateDescription());
//        String description = TestContext.get("titleText").toString();
        String description = TestContext.save("GeneratedNoteDescription", GeneratorUtils.generateDescription()).toString();
        Assert.assertTrue(editNoteModal.fillDescription(description));
    }

    @And("user clicks on add new note button")
    public void addNewNoteCreateButton() {
        Assert.assertTrue(homePage.clickOnAddNoteButton());
    }

    @And("user selects note category: {string}")
    public void selectNewNoteCategory(String category) {
        Assert.assertTrue(editNoteModal.selectCategory(category));
    }

    @And("user clicks on new note create button")
    public void newNoteCreateButton() {
        Assert.assertTrue(editNoteModal.clickOnCreateNoteButton());
    }

    @And("user clicks on existing note save button")
    public void saveExistingNoteAfterEdit() {
        Assert.assertTrue(editNoteModal.clickOnCreateNoteButton());
    }

    @And("user counts notes before")
    public void countNotesBefore() {
        int numOfNotes = homePage.getNumberOfNotesInPage();
        Assert.assertTrue(numOfNotes >= 0);
        TestContext.save("notesBefore", numOfNotes);
    }

    @And("user counts notes after")
    public void countNotesAfter() {
        homePage.waitForNotesLoaded();
        int numOfNotes = homePage.getNumberOfNotesInPage();
        Assert.assertTrue(numOfNotes >= 0);
        TestContext.save("notesAfter", numOfNotes);
    }

    @Then("number of notes should be {string}")
    public void numberOfNotesShouldBe(String notes) {
        Assert.assertEquals(TestContext.get("notesAfter").toString(), notes);
    }

    @And("user clicks on category {string} button")
    public void userClickOnCategoryButton(String buttonText) {
        Assert.assertTrue(homePage.clickOnCategoryButton(buttonText));
    }

    @Then("note was added successfully")
    public void noteAddedSuccessfully() {
        int before = (int) TestContext.get("notesBefore");
        int after = (int) TestContext.get("notesAfter");
        Assert.assertEquals(before + 1, after);
    }

    @Then("note was dec successfully")
    public void noteDecSuccessfully() {
        int before = (int) TestContext.get("notesBefore");
        int after = (int) TestContext.get("notesAfter");
        Assert.assertEquals(before, after + 1);
    }

    @When("user refreshes the web page")
    public void userRefreshesTheWebPage() {
        Assert.assertTrue(editNoteModal.refreshAndWaitForPageLoad());
    }

    @And("user clicks on grid note {string} button")
    public void clickOnGridNoteButton(String buttonName) {
        Assert.assertTrue(noteCardComponent.executeNoteCardAction(buttonName));
    }

    @And("note color matches category {string} color")
    public void noteColorMatchesCategory(String category) {
        String color = homePage.getNoteHeaderColor(TestContext.get("GeneratedNoteTitle").toString());
        Assert.assertEquals(color, category);
    }

    @And("user prepares new note title {string} to update note")
    public void newNoteTitleForUpdate(String title) {
        Assert.assertFalse(title.isBlank());
        TestContext.save("apiNoteTitle", title);
    }

    @And("user prepares new note description {string} to update note")
    public void newNoteDescriptionForUpdate(String description) {
        Assert.assertFalse(description.isBlank());
        TestContext.save("updateApiDescription", description);
    }

    @And("user prepares new note isCompleted {word} to update note")
    public void newNoteIsCompletedForUpdate(String completedValue) {
        boolean completed = Boolean.parseBoolean(completedValue);
        TestContext.save("updateApiIsCompleted", completed);
    }

    @And("user prepares new note category {string} to update note")
    public void newNoteCategoryForUpdate(String category) {
        Assert.assertFalse(category.isBlank());
        TestContext.save("updateApiCategory", category);
    }

    @Then("the CRUD Browser DevTools {string} response status code should be {string}")
    public void getCrudResponseStatusFromDevTools(String devAction, String status) {
        Map<String, Object> devToolsRequestData = homePage.createNoteAndCaptureApi(REQUEST_NOTES, devAction);
        Assert.assertEquals(devToolsRequestData.get("statusCode").toString(), status);
    }

    @Then("the Browser DevTools {string} response status code should be {string}")
    public void getBrowserResponseStatusFromDevTools(String devAction, String status) {
        Map<String, Object> devToolsRequestData = homePage.createNoteAndCaptureApi(REQUEST_LOGIN, devAction);
        Assert.assertEquals(devToolsRequestData.get("statusCode").toString(), status);
    }

    @When("user mocks GET notes response with {string}")
    public void userMocksGetNotesResponseWith(String jsonFilePath) {
        Assert.assertTrue(homePage.mockGetNoteFromAPI(jsonFilePath));
    }

    @When("user mocks POST notes failure with status {int} and message {string}")
    public void userMocksPostNotesFailure(int statusCode, String errorMessage) {
        Assert.assertTrue(homePage.mockCreateNoteFailure(NOTES, statusCode, errorMessage),
                "Failed to mock POST notes failure");
    }

    @When("user mocks POST login failure with status {int} and message {string}")
    public void userMocksPostLoginFailure(int statusCode, String errorMessage) {
        Assert.assertTrue(homePage.mockCreateNoteFailure(LOGIN, statusCode, errorMessage),
                "Failed to mock POST notes failure");
    }

    @When("user mocks PUT notes failure with status {int} and message {string}")
    public void userMocksPutNotesFailure(int statusCode, String errorMessage) {
        Assert.assertTrue(homePage.mockEditNoteFailure(NOTES, statusCode, errorMessage),
                "Failed to mock PUT notes failure");
    }

    @When("user mocks DELETE notes failure with status {int} and message {string}")
    public void userMocksDeleteNotesFailure(int statusCode, String errorMessage) {
        Assert.assertTrue(homePage.mockDeleteNoteFailure(NOTES, statusCode, errorMessage),
                "Failed to mock DELETE notes failure");
    }
}
