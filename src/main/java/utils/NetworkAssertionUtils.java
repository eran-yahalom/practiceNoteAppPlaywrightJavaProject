package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;

import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import pages.HomePage;

public final class NetworkAssertionUtils {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private NetworkAssertionUtils() {
    }

    public static Map<String, Object> captureCreateNoteResponse(Page page, String endUrl, String requestMethod) {
        String rawActionOrMethod = requestMethod.trim().toUpperCase(Locale.ROOT);
        String httpMethod = "POST_LOGIN".equals(rawActionOrMethod) ? "POST" : rawActionOrMethod;
        Runnable triggerAction = resolveTriggerAction(page, endUrl, rawActionOrMethod);

        Response apiResponse = page.waitForResponse(
                response -> {
                    String url = response.url();
                    String method = response.request().method();
                    boolean matchesEndpoint = endUrl != null && !endUrl.isBlank()
                            ? url.contains(endUrl)
                            : url.contains("/notes");
                    return matchesEndpoint && httpMethod.equalsIgnoreCase(method);
                },
                triggerAction
        );
        // ... המשך הקוד שלך

        // שלב 2: האזנה לבקשת הרשת תוך כדי ביצוע הלחיצה המתאימה
//        Response apiResponse = page.waitForResponse(
////                response -> response.url().contains("/notes")
//                response -> response.url().contains(endUrl)
//                        && normalizedMethod.equalsIgnoreCase(response.request().method()),
//                triggerAction
//        );

        // שלב 3: חילוץ הנתונים מהתגובה ומהבקשה
        int statusCode = apiResponse.status();
        String responseBody = readResponseBodySafely(apiResponse);
        String requestPayload = apiResponse.request().postData();

        // שלב 4: תיעוד אוטומטי ב-Allure לכל תרחיש (חיובי או שלילי)
//        AllureUtils.attachNetworkDetails(
//                "Network - " + normalizedMethod + " /notes",
//                apiResponse.url(),
//                normalizedMethod,
//                statusCode,
//                requestPayload,
//                responseBody
//        );

        // החזרת הנתונים ל-Step Definition לטובת ה-Assertions
        Map<String, Object> result = new HashMap<>();
        result.put("statusCode", statusCode);
        result.put("responseBody", responseBody);
        result.put("requestPayload", requestPayload);
        result.put("url", apiResponse.url());

        // חילוץ שדות מתוך responseBody רק אם קיים JSON תקין
        if (responseBody != null && !responseBody.isBlank() && !responseBody.startsWith("[Unable to read response body:")) {
            try {
                JsonNode rootNode = OBJECT_MAPPER.readTree(responseBody);
                JsonNode dataNode = rootNode.has("data") && !rootNode.get("data").isNull()
                        ? rootNode.get("data")
                        : rootNode;
                result.put("id", dataNode.path("id").asText(""));
                result.put("title", dataNode.path("title").asText(""));
                result.put("description", dataNode.path("description").asText(""));
                result.put("category", dataNode.path("category").asText(""));
            } catch (Exception e) {
                result.put("jsonParseError", e.getMessage());
            }
        }

        return result;
    }

    private static String readResponseBodySafely(Response apiResponse) {
        try {
            byte[] bodyBytes = apiResponse.body();
            if (bodyBytes == null || bodyBytes.length == 0) {
                return "";
            }
            return new String(bodyBytes, java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception e) {
            return "[Unable to read response body: " + e.getMessage() + "]";
        }
    }

    private static Runnable resolveTriggerAction(Page page, String endUrl, String rawActionOrMethod) {
        if ("POST_LOGIN".equals(rawActionOrMethod) || (endUrl != null && endUrl.contains("login"))) {
            return () -> page.getByTestId("login-submit").click();
        }
        return switch (rawActionOrMethod) {
            case "POST" -> () -> page.getByTestId("note-submit").click();
            case "PUT" -> () -> page.getByTestId("note-update-submit").click();
            case "DELETE" -> () -> page.getByTestId("note-delete-confirm").click();
            default -> throw new IllegalArgumentException("Unsupported request method: " + rawActionOrMethod);
        };
    }

    public static boolean mockGetNotesFromJson(Page page, String jsonFilePath) {
        if (jsonFilePath == null || jsonFilePath.isBlank()) {
            return false;
        }
        try {
            page.route("**/notes/api/notes", route -> {
                if ("GET".equalsIgnoreCase(route.request().method())) {
                    route.fulfill(new Route.FulfillOptions()
                            .setStatus(200)
                            .setContentType("application/json")
                            .setPath(Paths.get(jsonFilePath)));
                } else {
                    route.resume();
                }
            });
//            page.waitForTimeout(500);
//            page.reload();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean mockNotesActionFailure(Page page, String URL, String expectedMethod, int statusCode, String errorMessage) {
        if (errorMessage == null) {
            return false;
        }

        String errorJsonBody = String.format(
                "{\"success\":false,\"status\":%d,\"message\":\"%s\"}",
                statusCode,
                errorMessage.replace("\"", "\\\"")
        );

        try {
//            page.route("**/notes/api/notes/**", route -> {
            page.route(URL, route -> {
                String method = route.request().method();
                if (expectedMethod.equalsIgnoreCase(method)) {
                    route.fulfill(new Route.FulfillOptions()
                            .setStatus(statusCode)
                            .setContentType("application/json")
                            .setBody(errorJsonBody));
                } else {
                    route.resume();
                }
            });
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}