package utils;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public final class AllureUtils {

    private AllureUtils() {
    }

    public static void attachNetworkDetails(
            String label,
            String url,
            String method,
            int status,
            String reqBody,
            String resBody
    ) {
        String logContent = "Endpoint: " + method + " " + url + "\n"
                + "Status Code: " + status + "\n\n"
                + "=== Request Payload ===\n"
                + (reqBody != null ? reqBody : "<empty>") + "\n\n"
                + "=== Response Payload ===\n"
                + (resBody != null ? resBody : "<empty>");

        Allure.addAttachment(
                label + " - " + method + " (" + status + ")",
                "text/plain",
                new ByteArrayInputStream(logContent.getBytes(StandardCharsets.UTF_8)),
                ".txt"
        );
    }
}