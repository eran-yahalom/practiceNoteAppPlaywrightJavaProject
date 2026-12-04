package utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;

import java.util.HashMap;
import java.util.Map;

public final class NetworkAssertionUtils {

    private NetworkAssertionUtils() {
    }

    public static Map<String, Object> captureCreateNoteResponse(Page page, String title, String description) {
        // שלב 1: מילוי שדות הטופס ב-UI
        page.locator("#note-title").fill(title);
        page.locator("#note-description").fill(description);

        // שלב 2: האזנה לבקשת הרשת תוך כדי לחיצה על כפתור השמירה
        Response apiResponse = page.waitForResponse(
                response -> response.url().contains("/notes")
                        && "POST".equalsIgnoreCase(response.request().method()),
                () -> page.locator("#save-note-btn").click()
        );

        // שלב 3: חילוץ הנתונים מהתגובה ומהבקשה
        int statusCode = apiResponse.status();
        String responseBody = apiResponse.text();
        String requestPayload = apiResponse.request().postData();

        // שלב 4: תיעוד אוטומטי ב-Allure לכל תרחיש (חיובי או שלילי)
        AllureUtils.attachNetworkDetails(
                "Network - /notes",
                apiResponse.url(),
                "POST",
                statusCode,
                requestPayload,
                responseBody
        );

        // החזרת הנתונים ל-Step Definition לטובת ה-Assertions
        Map<String, Object> result = new HashMap<>();
        result.put("statusCode", statusCode);
        result.put("responseBody", responseBody);
        result.put("requestPayload", requestPayload);
        result.put("url", apiResponse.url());
        return result;
    }
}