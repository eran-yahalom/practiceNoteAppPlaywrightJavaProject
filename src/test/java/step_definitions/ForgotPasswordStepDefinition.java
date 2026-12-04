package step_definitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ForgotPasswordPage;
import utils.GeneratorUtils;
import utils.TestContext;

public class ForgotPasswordStepDefinition {
    ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage();

    @When("user fills in existing user in forgot password field")
    public void userClicksOnWelcomePageLoginButton() {
        Assert.assertTrue(forgotPasswordPage.fillUserName(TestContext.getUserEmail()));
    }

    @And("user clicks on send me reset link button")
    public void clickOnSendMeResetLinkButton() {
        Assert.assertTrue(forgotPasswordPage.clickOnSendMeResetLinkButton());
    }

    @And("reset password message was sent successfully")
    public void resetPasswordMessageWasSentSuccessfully() {
        Assert.assertTrue(forgotPasswordPage.isSuccessMessageVisible());
        Assert.assertTrue(forgotPasswordPage.isSuccessMessageContainsUserMail(TestContext.getUserEmail()));
    }

    @And("user clicks on the go back to home page link")
    public void clickOnGoBackToHomePageLink() {
        Assert.assertTrue(forgotPasswordPage.clickOnGoBackToHomePageLink());
    }

    @When("user fills in non existing user in forgot password field")
    public void fillsInNonExistingUserInResetPasswordField() {
        Assert.assertTrue(forgotPasswordPage.fillUserName(GeneratorUtils.generateEmail()));
    }
}
