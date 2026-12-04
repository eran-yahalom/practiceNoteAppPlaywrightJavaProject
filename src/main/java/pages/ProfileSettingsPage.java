package pages;

import com.microsoft.playwright.Locator;

public class ProfileSettingsPage extends BasePage {
    private final Locator userIdField = testIdLocator("user-id");
    private final Locator phoneNumberField = testIdLocator("user-phone");
    private final Locator emailAddressField = testIdLocator("user-email");
    private final Locator companyNameField = testIdLocator("user-company");
    private final Locator fullNameField = testIdLocator("user-name");
    private final Locator updateProfileButton = testIdLocator("update-profile");
    private final Locator deleteAccountButton = testIdLocator("delete-account");

    public boolean clickOnUpdateProfileButton() {
        return clickOnButton(updateProfileButton);
    }

    public boolean clickOnDeleteAccountButtonButton() {
        return clickOnButton(deleteAccountButton);
    }

    public boolean fillUserIdField(String text) {
        return fillInField(userIdField, text);
    }

    public String getUserIdFieldData() {
        return getTextFromTextField(userIdField);
    }

    public String getUserEmailFieldData() {
        return getTextFromTextField(emailAddressField);
    }

    public String getUserPhoneFieldData() {
        return getTextFromTextField(phoneNumberField);
    }

    public String getUserCompanyFieldData() {
        return getTextFromTextField(companyNameField);
    }

    public String getUserFullNameFieldData() {
        return getTextFromTextField(fullNameField);
    }
}
