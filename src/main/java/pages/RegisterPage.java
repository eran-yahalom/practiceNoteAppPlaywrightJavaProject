package pages;

import com.microsoft.playwright.Locator;

public class RegisterPage extends BasePage {

    private final Locator registerEmailField = testIdLocator("register-email");
    private final Locator registerNameField = testIdLocator("register-name");
    private final Locator registerPasswordField = testIdLocator("register-password");
    private final Locator registerConfirmPasswordField = testIdLocator("register-confirm-password");
    private final Locator registerButton = testIdLocator("register-submit");
    private final Locator clickHereToLoginLink=testIdLocator("login-view");

    public boolean fillInEmail(String email) {
        return fillInField(registerEmailField, email);
    }

    public boolean fillInUserName(String name) {
        return fillInField(registerNameField, name);
    }

    public boolean fillInPassword(String password) {
        return fillInField(registerPasswordField, password);
    }

    public boolean fillInConfirmPassword(String password) {
        return fillInField(registerConfirmPasswordField, password);
    }

    public boolean clickOnRegisterButton() {
        return clickOnButton(registerButton);
    }
}

