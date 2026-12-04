package utils;

import com.microsoft.playwright.Locator;

public class GeneralUtils {

    public static boolean clickOnRowButtonByTextInRow(
            Locator rows,
            String textSelector,
            String buttonSelector,
            String text
    ) {
        if (rows == null || text == null || text.isBlank()) {
            return false;
        }

        int count = rows.count();
        for (int i = 0; i < count; i++) {
            try {
                Locator row = rows.nth(i);
                String rowText = row.locator(textSelector).textContent();
                if (rowText != null && rowText.trim().equalsIgnoreCase(text.trim())) {
                    row.locator(buttonSelector).click();
                    return true;
                }
            } catch (Exception e) {
                // Continue checking remaining rows
            }
        }
        return false;
    }
}