package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import utils.NetworkAssertionUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.function.BooleanSupplier;

@Slf4j
public class HomePage extends BasePage {

    private final Locator MyNotesLink = textLocator("home");
    private final Locator profileButton = textLocator("Profile");
    private final Locator logoutButton = textLocator("Logout");
    private final Locator searchNotesField = testIdLocator("search-input");
    private final Locator searchNotesFieldButton = testIdLocator("search-btn");
    private final Locator addNewNoteButton = testIdLocator("add-new-note");
    private final Locator allButton = testIdLocator("category-all");
    private final Locator homeButton = testIdLocator("category-home");
    private final Locator workButton = testIdLocator("category-work");
    private final Locator personalButton = testIdLocator("category-personal");
    private final Locator noteCards = testIdLocator("note-card");
    private final Locator homePageBreadCrumbLink = cssLocator("//*[contains(text(),'The App')]").first();
    private final Locator practiceBreadCrumbLink = cssLocator(".breadcrumb.small>li:nth-child(1)");

    public boolean clickOnCardButtonByCardName(String cardText, String buttonName) {
        return clickCardButtonByName(noteCards, cardText, buttonName);
    }

    public String getNoteHeaderColor(String cardText) {
        return getNoteColorByNoteTitle(noteCards, cardText);
    }

    public boolean isCardVisible(String cardText) {
        return isCardDisplayedByText(noteCards, cardText);
    }

    public boolean isHomePageDisplayed() {
        return isDisplayed(MyNotesLink);
    }

    public boolean clickOnAddNoteButton() {
        return clickOnButton(addNewNoteButton);
    }

    public boolean clickOnAllButton() {
        return clickOnButton(allButton);
    }

    public boolean clickOnWorkButton() {
        return clickOnButton(workButton);
    }

    public boolean clickOnPersonalButton() {
        return clickOnButton(personalButton);
    }

    public boolean clickOnHomeButton() {
        return clickOnButton(homeButton);
    }

    public int getNumberOfNotesInPage() {
        return getNoteCardsCount(noteCards);
    }

    public boolean clickOnLogoutButton() {
        return clickOnButton(logoutButton);
    }

    public boolean isViewPageButtonsDisplayed() {
        return isDisplayed(searchNotesFieldButton)
                && isDisplayed(addNewNoteButton)
                && isDisplayed(allButton)
                && isDisplayed(homeButton)
                && isDisplayed(workButton)
                && isDisplayed(personalButton);
    }

    public boolean clickOnCategoryButton(String actionName) {
        if (actionName == null) {
            return false;
        }

        Map<String, BooleanSupplier> cardActions = Map.of(
                "all", this::clickOnAllButton,
                "home", this::clickOnHomeButton,
                "work", this::clickOnWorkButton,
                "personal", this::clickOnPersonalButton
        );

        BooleanSupplier selectedAction = cardActions.get(actionName.trim().toLowerCase());
        return selectedAction != null && selectedAction.getAsBoolean();
    }

    public Map<String, Object> createNoteAndCaptureApi(String endUrl, String devAction) {
        return NetworkAssertionUtils.captureCreateNoteResponse(page, endUrl, devAction);
    }

    public boolean mockGetNoteFromAPI(String jsonFilePath) {
        return NetworkAssertionUtils.mockGetNotesFromJson(page, jsonFilePath);
    }

    public boolean mockNotesFailure(String url, String expectedMethod, int statusCode, String errorMessage) {
        return NetworkAssertionUtils.mockNotesActionFailure(page, url, expectedMethod, statusCode, errorMessage);
    }


    public boolean isAddNoteButtonVisible() {
        try {
            addNewNoteButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            return addNewNoteButton.isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean mockCreateNoteFailure(String url, int statusCode, String errorMessage) {
        return mockNotesFailure(url, "POST", statusCode, errorMessage);
    }

    public boolean mockEditNoteFailure(String url, int statusCode, String errorMessage) {
        return mockNotesFailure(url, "PUT", statusCode, errorMessage);
    }

    public boolean mockDeleteNoteFailure(String url, int statusCode, String errorMessage) {
        return mockNotesFailure(url, "DELETE", statusCode, errorMessage);
    }

    public void waitForNotesLoaded() {
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE, new Page.WaitForLoadStateOptions().setTimeout(10000));
            if (noteCards != null && noteCards.count() > 0) {
                noteCards.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
            }
        } catch (PlaywrightException e) {
            log.debug("Timed out waiting for notes to finish loading", e);
        }
    }
}
