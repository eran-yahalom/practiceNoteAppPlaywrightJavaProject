package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.NoSuchElementException;

public class GeneralUtils {

    public static boolean clickOnRowButtonByTextInRow(List<WebElement> rows, By elementTextLocator, By buttonLocator, String text) {
        if (rows == null || rows.isEmpty() || text.isBlank()) {
            return false;
        }

        for (WebElement row : rows) {
            try {
                WebElement button = row.findElement(buttonLocator);
                WebElement textElement = row.findElement(elementTextLocator);

                if (textElement.getText().equalsIgnoreCase(text)) {
                    button.click();
                    return true;
                }
            } catch (NoSuchElementException | StaleElementReferenceException e) {
                continue;
            }
        }
        return false;
    }
}
