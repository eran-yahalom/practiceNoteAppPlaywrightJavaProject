package pages.Components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import pages.BasePage;

import java.util.Map;
import java.util.function.BooleanSupplier;

public class ConfirmationModal extends BasePage {
    private final Locator modalTitle = cssLocator(".modal-title.h5.ms-2");
    private final Locator modelDescription = cssLocator(".modal-body.ms-2.me-2.p-2.pt-0");
    private final Locator confirmOrDeleteButton = testIdLocator("note-delete-confirm");
    private final Locator cancelButton = textLocator("note-delete-cancel-2");
    private final Locator closeButton = testIdLocator("note-delete-cancel-1");

    public boolean isDisplayed() {
        try {
            modalTitle.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean confirmOrDelete() {
        return clickOnButton(confirmOrDeleteButton);
    }

    public boolean cancel() {
        return clickOnButton(cancelButton);
    }

    public boolean close() {
        return clickOnButton(closeButton);
    }

    public boolean executePopUpAction(String actionName) {
        if (actionName == null) {
            return false;
        }

        Map<String, BooleanSupplier> cardActions = Map.of(
                "delete", this::confirmOrDelete,
                "cancel", this::cancel,
                "close", this::close
        );

        BooleanSupplier selectedAction = cardActions.get(actionName.trim().toLowerCase());
        return selectedAction != null && selectedAction.getAsBoolean();
    }
}