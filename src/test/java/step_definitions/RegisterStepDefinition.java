package step_definitions;

import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.RegisterPage;

public class RegisterStepDefinition {
    RegisterPage registerPage = new RegisterPage();

    @When("user fills in confirm password: {string}")
    public void userFillsInConfirmPassword(String password) {
        Assert.assertTrue(registerPage.fillInConfirmPassword(password));
    }

    @When("user fills in user name: {string}")
    public void userFillsInUserName(String name) {
        Assert.assertTrue(registerPage.fillInUserName(name));
    }

    @When("user clicks on register button")
    public void clickOnRegisterPageRegisterButton() {
        Assert.assertTrue(registerPage.clickOnRegisterButton());
    }
}
