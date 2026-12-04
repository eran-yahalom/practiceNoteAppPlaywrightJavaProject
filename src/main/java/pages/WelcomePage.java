package pages;

import com.microsoft.playwright.Locator;

public class WelcomePage extends BasePage {
    private final Locator loginButton = textLocator("Login");
    private final Locator createNewAccountButton = testIdLocator("open-register-view");

    public boolean clickOnLoginButton() {
        return clickOnButton(loginButton);
    }

    public boolean clickOnCreateAccountButton() {
        return clickOnButton(createNewAccountButton);
    }
}
