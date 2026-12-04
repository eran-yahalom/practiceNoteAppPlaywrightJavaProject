package pages.Components;

import com.microsoft.playwright.Locator;
import pages.BasePage;

import java.util.Map;
import java.util.function.BooleanSupplier;

public class NoteCardComponent extends BasePage {
    private final Locator deleteButton = testIdLocator("note-delete");
    private final Locator editButton = testIdLocator("note-edit");
    private final Locator viewButton = testIdLocator("note-view");
    private final Locator checkBox = testIdLocator("toggle-note-switch");
    private final Locator creationDateText = testIdLocator("note-card-updated-at");
    private final Locator noteTitleText = testIdLocator("note-card-title");
    private final Locator noteDescriptionText = testIdLocator("note-card-description");
    private final Locator noteCategory = testIdLocator("note-category");


    public boolean clickOnDeleteButton() {
        return clickOnButton(deleteButton);
    }

    public boolean clickOnEditButton() {
        return clickOnButton(editButton);
    }

    public boolean clickOnViewButton() {
        return clickOnButton(viewButton);
    }

    public boolean clickOnCheckbox() {
        return clickOnButton(checkBox);
    }

    public boolean executeNoteCardAction(String actionName) {
        if (actionName == null) {
            return false;
        }

        Map<String, BooleanSupplier> cardActions = Map.of(
                "delete", this::clickOnDeleteButton,
                "edit", this::clickOnEditButton,
                "view", this::clickOnViewButton,
                "checkbox", this::clickOnCheckbox
        );

        BooleanSupplier selectedAction = cardActions.get(actionName.trim().toLowerCase());
        return selectedAction != null && selectedAction.getAsBoolean();
    }

    public boolean descriptionTextUpdated(String text) {
        return isElementTextEqualTo(noteDescriptionText, text);
    }

    public boolean titleTextUpdated(String text) {
        return isElementTextEqualTo(noteTitleText, text);
    }

    public boolean isViewPageButtonsDisplayed() {
        return isDisplayed(viewButton);
    }

    public String getNoteTitle() {
        return getText(noteTitleText);
    }

    public String getNoteDescription() {
        return getText(noteDescriptionText);
    }

    public boolean isCompletedCheckBoxChecked() {
        return isCheckBoxChecked(checkBox);
    }
    public String getNoteCategory(){
        return getSelectedDropdownText(noteCategory);
    }
}
