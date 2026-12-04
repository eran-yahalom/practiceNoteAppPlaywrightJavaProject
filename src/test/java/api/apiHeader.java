package api;

import java.util.HashMap;
import java.util.Map;

public class apiHeader {

    public static Map<String, String> getHeader(String authToken) {
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");
        header.put("x-auth-token", authToken);

        return header;
    }

    public static Map<String, String> getBasicHeader() {
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");

        return header;
    }


    public static Map<String, Object> getRegularHeader(String apiKey, String secretKey) {
        Map<String, Object> header = new HashMap<>();
        header.put("Content-Type", "application/json");
        header.put("api-key", apiKey);
        header.put("secret-key", secretKey);

        return header;
    }


    public static Map<String, Object> getBearerTokenHeader(String authToken) {
        Map<String, Object> header = new HashMap<>();
        header.put("Content-Type", "application/json");
        header.put("Authorization", "Bearer " + authToken);

        return header;
    }

    public static Map<String, Object> getHeader() {
        Map<String, Object> header = new HashMap<>();
        header.put("Content-Type", "application/json");

        return header;
    }
}
