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
import java.util.NoSuchElementException;

@Slf4j
public class BasePage {
    protected Page page;

    public BasePage() {
        this.page = DriverFactory.getPage();
        if (this.page == null) {
            log.info("Checking if checkbox is selected");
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

    protected Locator labelLocator(String testId) {
        return page.getByLabel(testId);
    }

    protected Locator labelLocator(String firstLabel, String... additionalLabels) {
        Locator combined = page.getByLabel(firstLabel);
        for (String label : additionalLabels) {
            combined = combined.or(page.getByLabel(label));
        }
        return combined;
    }

    public void waitForMillis(long milliseconds) {
        page.waitForTimeout(milliseconds);
    }

    protected boolean clickOnButton(Locator element) {
        try {
            element.click();
            return true;
        } catch (Exception e) {
            log.error("cant click on button");
            return false;
        }
    }

    public boolean isElementTextEqualTo(Locator element, String text) {
        return getText(element).equals(text);
    }

    public boolean fillInField(Locator element, String text) {
        try {
            element.clear();
            element.fill(text);
            return true;
        } catch (Exception e) {
            log.error("cant fill in the text field");
            return false;
        }
    }

    public boolean isDisplayed(Locator element) {
        try {
            element.waitFor(new Locator.WaitForOptions().setTimeout(10000));
            return element.isVisible();
        } catch (Exception e) {
            log.error("element us not displayed");
            return false;
        }
    }

    public boolean isDisabled(Locator element) {
        try {
            element.waitFor(new Locator.WaitForOptions().setTimeout(10000));
            return element.isDisabled();
        } catch (Exception e) {
            log.error("element is not disabled");
            return false;
        }
    }

    public String getText(Locator element) {
        try {
            String text = element.textContent();
            return (text == null || text.isBlank()) ? "" : text.trim();
        } catch (Exception e) {
            log.error("cant get element text");
            return "";
        }
    }

    public String getTextFronTextField(Locator element) {
        try {
            String text = element.inputValue();
            return (text == null || text.isBlank()) ? "" : text.trim();
        } catch (Exception e) {
            log.error("cant get element text from text field");
            return "";
        }
    }

    public void refreshPage() {
        page.reload();
    }

    public boolean scrollToAndClickButton(Locator button) {
        if (button == null) {
            log.warn("Cannot scroll to and click button because locator is null");
            return false;
        }

        try {
            button.scrollIntoViewIfNeeded();
            button.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));

            if (!button.isEnabled()) {
                log.warn("Button is visible but disabled; cannot click");
                return false;
            }

            button.click();
            return true;
        } catch (Exception e) {
            log.error("Failed to scroll to and click button", e);
            return false;
        }
    }

    public boolean selectOptionByKeyboard(Locator element, String value) {
        try {
            element.press("ArrowDown");
            List<String> selected = element.selectOption(new SelectOption().setValue(value));
            element.press("Enter");
            return selected.contains(value) || value.equals(element.inputValue());
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean selectByLabel(Locator dropdown, String label) {
        try {
            dropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            dropdown.selectOption(new SelectOption().setLabel(label));
            return true;
        } catch (PlaywrightException e) {
            return false;
        }
    }

    protected boolean selectByValue(Locator dropdown, String value) {
        try {
            dropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            dropdown.selectOption(value);
            return true;
        } catch (PlaywrightException e) {
            return false;
        }
    }

    public boolean clickCardButtonByName(Locator cards, String cardName, String buttonText) {
        Locator matchingCard = cards
                .filter(new Locator.FilterOptions().setHasText(cardName))
                .first();

        try {
            matchingCard.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
        } catch (PlaywrightException e) {
            return false;
        }

        Locator targetButton = matchingCard
                .getByText(buttonText, new Locator.GetByTextOptions().setExact(false))
                .first();
        try {
            targetButton.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
        } catch (PlaywrightException e) {
            return false;
        }

        targetButton.click();
        return true;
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
        } catch (PlaywrightException e) {
            return "";
        }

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
    }

    public boolean isCardDisplayedByText(Locator cards, String cardText) {
        Locator matchingCard = cards
                .filter(new Locator.FilterOptions().setHasText(cardText))
                .first();
        try {
            matchingCard.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            return true;
        } catch (PlaywrightException e) {
            return false;
        }
    }

    public boolean clickCardToggleSwitchByName(Locator cards, String cardName) {
        Locator matchingCard = cards
                .filter(new Locator.FilterOptions().setHasText(cardName))
                .first();

        try {
            matchingCard.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
        } catch (PlaywrightException e) {
            return false;
        }

        Locator toggleSwitch = matchingCard
                .locator("[data-testid=\"toggle-note-switch\"]")
                .first();

        try {
            toggleSwitch.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
        } catch (PlaywrightException e) {
            return false;
        }

        toggleSwitch.click();
        return true;
    }

    public boolean isToastMessageVisible(String text) {
//        refreshAndWaitForPageLoad();
        Locator toastOrLabel = page.getByText(text).or(page.getByLabel(text)).first();

        try {
            toastOrLabel.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(3000));
            return true;
        } catch (PlaywrightException e) {
            log.error("cant get the required text");
            return false;
        }
    }

    public boolean navigateToURL(String url) {
        try {
            page.navigate(url);
            return true;
        } catch (NoSuchElementException e) {
            log.error("cant navigate to required URL");
            return false;
        }
    }

    public boolean clickOnCheckbox(Locator locator) {
        try {
            locator.check();
            return true;
        } catch (Exception e) {
            log.error("cant click on checkBox");
            return false;
        }
    }

    public boolean isCheckBoxChecked(Locator locator) {
        try {
            return locator.isChecked();
        } catch (Exception e) {
            log.error("checkBox is not selected");
            return false;
        }
    }

    public int getNoteCardsCount(Locator locator) {
        try {
            locator.first().waitFor(new Locator.WaitForOptions().setTimeout(5000));
        } catch (PlaywrightException ignored) {
            log.error("cant get the note count");
            return 0;
        }
        return locator.count();
    }

    public boolean refreshAndWaitForPageLoad() {
        try {
            page.reload(new Page.ReloadOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
            page.waitForLoadState(LoadState.LOAD, new Page.WaitForLoadStateOptions().setTimeout(10000));
            return true;
        } catch (PlaywrightException e) {
            log.error("web page didn't load properly");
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
            log.error("cant get the selected drop down text");
            return "";
        }
    }
}