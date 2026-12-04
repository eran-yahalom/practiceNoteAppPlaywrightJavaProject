package pages;

import com.microsoft.playwright.Locator;

public class LoginPage extends BasePage {
    private final Locator userElement = labelLocator("Email address", "user");
    private final Locator passwordElement = labelLocator("Password");
    private final Locator loginButton = cssLocator("[type='submit']");
    private final Locator forgotPasswordLink = cssLocator("#forgotPasswordLink");
    private final Locator createFreeAccountLink = testIdLocator("register-view");
    private final Locator loginWithGoogleButton = testIdLocator("login-with-google");
    private final Locator loginWithLinkedInButton = testIdLocator("login-with-linkedin");
    private final Locator googleAccountLink = cssLocator("[class='Dl08I']>li:nth-child(1)>div");


    public boolean fillInUser(String userName) {
        return fillInField(userElement, userName);
    }

    public boolean fillInPassword(String password) {
        return fillInField(passwordElement, password);
    }

    public boolean clickOnLoginButton() {
        return clickOnButton(loginButton);
    }

    public boolean clickOnLoginWithGoogleButton() {
        return clickOnButton(loginWithGoogleButton);
    }

    public boolean clickOnGoogleAccountLink() {
        return clickOnButton(googleAccountLink);
    }

    public boolean clickOnForgotPasswordLink() {
        return clickOnButton(forgotPasswordLink);
    }

    public boolean clickOnCreateFreeAccountLink() {
        return clickOnButton(createFreeAccountLink);
    }

}
