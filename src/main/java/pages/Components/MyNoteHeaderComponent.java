package pages.Components;

import com.microsoft.playwright.Locator;
import pages.BasePage;

public class MyNoteHeaderComponent extends BasePage {
    private final Locator myNotesLink = testIdLocator("home");
    private final Locator profileButton = testIdLocator("profile");
    private final Locator logoutButton = testIdLocator("logout");

    public boolean goToHomePage() {
        return clickOnButton(myNotesLink);
    }

    public boolean clickOnProfileButton() {
        return clickOnButton(profileButton);
    }

    public boolean clickOnLogoutButton() {
        return clickOnButton(logoutButton);
    }
}
