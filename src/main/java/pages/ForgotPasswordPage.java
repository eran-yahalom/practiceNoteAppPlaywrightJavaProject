package pages;

import com.microsoft.playwright.Locator;

public class ForgotPasswordPage extends BasePage {

    private final Locator userElement = labelLocator("Email address", "user");
    private final Locator sendMeResetLinkButton = testIdLocator("forgot-password-submit");
    private final Locator goBackToHomePageLink = testIdLocator("login-view");
    private final Locator resetPasswordSuccessMessage = testIdLocator("alert-message");

    public boolean clickOnSendMeResetLinkButton() {
        return clickOnButton(sendMeResetLinkButton);
    }

    public boolean clickOnGoBackToHomePageLink() {
        return clickOnButton(goBackToHomePageLink);
    }

    public boolean fillUserName(String text) {
        return fillInField(userElement, text);
    }

    public boolean isSuccessMessageVisible() {
        return isDisplayed(resetPasswordSuccessMessage);
    }

    public boolean isSuccessMessageContainsUserMail(String mail) {
        return getText(resetPasswordSuccessMessage).contains(mail);
    }
}
