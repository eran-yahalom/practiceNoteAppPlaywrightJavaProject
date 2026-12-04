package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.options.WaitUntilState;
import lombok.extern.slf4j.Slf4j;
import utils.DriverFactory;

import java.util.List;
import java.util.Map;

@Slf4j
public class BasePage {
    protected final Page page;

    public BasePage() {
        this.page = DriverFactory.getPage();
        if (this.page == null) {
            throw new IllegalStateException(
                    "Page is null. Ensure @Before(@ui) initialized DriverFactory before creating page objects."
            );
        }
    }

    protected Locator cssLocator(String selector) {
        return page.locator(selector);
    }

    protected Locator textLocator(String text) {
        return page.getByText(text);
    }

    protected Locator testIdLocator(String testId) {
        return page.getByTestId(testId);
    }

    protected Locator labelLocator(String label) {
        return page.getByLabel(label);
    }

    protected Locator labelLocator(String firstLabel, String... additionalLabels) {
        Locator combined = page.getByLabel(firstLabel);
        for (String label : additionalLabels) {
            combined = combined.or(page.getByLabel(label));
        }
        return combined;
    }

    public boolean navigateToURL(String url) {
        if (url == null || url.isBlank()) {
            log.warn("Cannot navigate because URL is null or blank");
            return false;
        }
        try {
            page.navigate(url);
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to navigate to URL: {}", url, e);
            return false;
        }
    }

    public void refreshPage() {
        try {
            page.reload();
        } catch (PlaywrightException e) {
            log.error("Failed to refresh page", e);
        }
    }

    public boolean refreshAndWaitForPageLoad() {
        try {
            page.reload(new Page.ReloadOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
            page.waitForLoadState(LoadState.LOAD, new Page.WaitForLoadStateOptions().setTimeout(10000));
            return true;
        } catch (PlaywrightException e) {
            log.error("Page did not finish loading after refresh", e);
            return false;
        }
    }

    public boolean clickOnButton(Locator element) {
        if (element == null) {
            log.warn("Cannot click button because locator is null");
            return false;
        }
        try {
            element.click();
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to click button", e);
            return false;
        }
    }

    public boolean scrollToAndClickButton(Locator button) {
        if (button == null) {
            log.warn("Cannot scroll to and click button because locator is null");
            return false;
        }
        try {
            button.scrollIntoViewIfNeeded();
            button.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            if (!button.isEnabled()) {
                log.warn("Button is visible but disabled; cannot click");
                return false;
            }
            button.click();
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to scroll to and click button", e);
            return false;
        }
    }

    public boolean fillInField(Locator element, String text) {
        if (element == null) {
            log.warn("Cannot fill field because locator is null");
            return false;
        }
        try {
            element.clear();
            element.fill(text != null ? text : "");
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to fill text field", e);
            return false;
        }
    }

    public boolean isDisplayed(Locator element) {
        if (element == null) {
            return false;
        }
        try {
            element.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(10000));
            return true;
        } catch (PlaywrightException e) {
            log.debug("Element is not displayed", e);
            return false;
        }
    }

    public boolean isDisabled(Locator element) {
        if (element == null) {
            return false;
        }
        try {
            element.waitFor(new Locator.WaitForOptions().setTimeout(10000));
            return element.isDisabled();
        } catch (PlaywrightException e) {
            log.debug("Could not verify if element is disabled", e);
            return false;
        }
    }

    public String getText(Locator element) {
        if (element == null) {
            return "";
        }
        try {
            String text = element.textContent();
            return (text == null || text.isBlank()) ? "" : text.trim();
        } catch (PlaywrightException e) {
            log.error("Failed to get element text", e);
            return "";
        }
    }

    public String getTextFromTextField(Locator element) {
        if (element == null) {
            return "";
        }
        try {
            String text = element.inputValue();
            return (text == null || text.isBlank()) ? "" : text.trim();
        } catch (PlaywrightException e) {
            log.error("Failed to get text from input field", e);
            return "";
        }
    }

    public boolean isElementTextEqualTo(Locator element, String expectedText) {
        return getText(element).equals(expectedText);
    }

    public boolean selectOptionByKeyboard(Locator element, String value) {
        if (element == null) {
            log.warn("Cannot select option by keyboard because element locator is null");
            return false;
        }
        try {
            element.press("ArrowDown");
            List<String> selected = element.selectOption(new SelectOption().setValue(value));
            element.press("Enter");
            return selected.contains(value) || value.equals(element.inputValue());
        } catch (PlaywrightException e) {
            log.error("Failed to select option by keyboard for value: {}", value, e);
            return false;
        }
    }

    public boolean selectByLabel(Locator dropdown, String label) {
        if (dropdown == null) {
            log.warn("Cannot select by label because dropdown locator is null");
            return false;
        }
        try {
            dropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            dropdown.selectOption(new SelectOption().setLabel(label));
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to select option by label: {}", label, e);
            return false;
        }
    }

    public boolean selectByValue(Locator dropdown, String value) {
        if (dropdown == null) {
            log.warn("Cannot select by value because dropdown locator is null");
            return false;
        }
        try {
            dropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            dropdown.selectOption(value);
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to select option by value: {}", value, e);
            return false;
        }
    }

    public String getSelectedDropdownText(Locator selectLocator) {
        if (selectLocator == null) {
            return "";
        }
        try {
            selectLocator.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            return selectLocator.locator("option:checked").innerText().trim();
        } catch (PlaywrightException e) {
            log.error("Failed to get selected dropdown text", e);
            return "";
        }
    }

    public boolean clickOnCheckbox(Locator locator) {
        if (locator == null) {
            log.warn("Cannot check checkbox because locator is null");
            return false;
        }
        try {
            locator.check();
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to check checkbox", e);
            return false;
        }
    }

    public boolean isCheckBoxChecked(Locator locator) {
        if (locator == null) {
            return false;
        }
        try {
            return locator.isChecked();
        } catch (PlaywrightException e) {
            log.error("Failed to check if checkbox is selected", e);
            return false;
        }
    }

    public boolean isToastMessageVisible(String text) {
        if (text == null || text.isBlank()) {
            return false;
        }
        Locator toastOrLabel = page.getByText(text).or(page.getByLabel(text)).first();
        try {
            toastOrLabel.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(3000));
            return true;
        } catch (PlaywrightException e) {
            log.debug("Toast message not visible: {}", text, e);
            return false;
        }
    }

    public boolean isCardDisplayedByText(Locator cards, String cardText) {
        if (cards == null || cardText == null) {
            return false;
        }
        Locator matchingCard = cards
                .filter(new Locator.FilterOptions().setHasText(cardText))
                .first();
        try {
            matchingCard.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            return true;
        } catch (PlaywrightException e) {
            log.debug("Card with text '{}' is not displayed", cardText, e);
            return false;
        }
    }

    public boolean clickCardButtonByName(Locator cards, String cardName, String buttonText) {
        if (cards == null || cardName == null || buttonText == null) {
            return false;
        }
        Locator matchingCard = cards
                .filter(new Locator.FilterOptions().setHasText(cardName))
                .first();
        try {
            matchingCard.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            Locator targetButton = matchingCard
                    .getByText(buttonText, new Locator.GetByTextOptions().setExact(false))
                    .first();
            targetButton.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            targetButton.click();
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to click button '{}' on card '{}'", buttonText, cardName, e);
            return false;
        }
    }

    public boolean clickCardToggleSwitchByName(Locator cards, String cardName) {
        if (cards == null || cardName == null) {
            return false;
        }
        Locator matchingCard = cards
                .filter(new Locator.FilterOptions().setHasText(cardName))
                .first();
        try {
            matchingCard.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            Locator toggleSwitch = matchingCard
                    .locator("[data-testid=\"toggle-note-switch\"]")
                    .first();
            toggleSwitch.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            toggleSwitch.click();
            return true;
        } catch (PlaywrightException e) {
            log.error("Failed to toggle switch on card '{}'", cardName, e);
            return false;
        }
    }

    public String getNoteColorByNoteTitle(Locator cards, String cardName) {
        if (cards == null || cardName == null) {
            return "";
        }
        Locator matchingCard = cards
                .filter(new Locator.FilterOptions().setHasText(cardName))
                .first();
        try {
            matchingCard.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            Locator noteHeader = matchingCard
                    .locator("[data-testid=\"note-card-title\"]")
                    .first();
            Object rawColor = noteHeader.evaluate("el => getComputedStyle(el).backgroundColor");
            if (rawColor == null) {
                return "";
            }
            String computedColor = rawColor.toString().trim();
            Map<String, String> colorNames = Map.of(
                    "rgb(50, 140, 160)", "Green",
                    "rgb(92, 107, 192)", "Blue",
                    "rgb(255, 145, 0)", "Orange"
            );
            return colorNames.getOrDefault(computedColor, computedColor);
        } catch (PlaywrightException e) {
            log.error("Failed to get note color for card '{}'", cardName, e);
            return "";
        }
    }

    public int getNoteCardsCount(Locator locator) {
        if (locator == null) {
            return 0;
        }
        try {
            locator.first().waitFor(new Locator.WaitForOptions().setTimeout(5000));
            return locator.count();
        } catch (PlaywrightException e) {
            log.debug("Could not get note cards count", e);
            return 0;
        }
    }

}