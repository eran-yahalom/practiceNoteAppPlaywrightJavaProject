package pages;

import com.microsoft.playwright.Locator;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class EditNoteModal extends BasePage {

    private final Locator categoryDropDown = testIdLocator("note-category");
    private final Locator completedCheckBox = testIdLocator("note-completed");
    private final Locator titleField = testIdLocator("note-title");
    private final Locator descriptionField = testIdLocator("note-description");
    private final Locator noteHeader = cssLocator(".modal-title");
    private final Locator createButton = testIdLocator("note-submit");
    private final Locator cancelButton = testIdLocator("note-cancel");


    public boolean selectCategory(String value) {
        return selectByValue(categoryDropDown, value);
    }

    public boolean checkCompleteCheckBox() {
        return clickOnCheckbox(completedCheckBox);
    }

    public boolean fillTitle(String title) {
        return fillInField(titleField, title);
    }

    public boolean fillDescription(String description) {
        return fillInField(descriptionField, description);
    }

    public boolean clickOnCreateNoteButton() {
        log.info("CREATE NOTE CLICKED ON PAGE -> " + System.identityHashCode(page));
        return clickOnButton(createButton);
    }

    public boolean isCancelButtonDisabled() {
        return isDisabled(cancelButton);
    }
}
