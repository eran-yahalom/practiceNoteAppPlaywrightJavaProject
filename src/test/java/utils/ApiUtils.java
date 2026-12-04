package utils;

import api.ApiManager;

public class ApiUtils {

    private ApiUtils() {
    }

    public static String ensureAuthToken(ApiManager apiManager,String email,String password) {
        String token = TestContext.getAuthToken();
        if (token == null || token.isBlank()) {
            token = apiManager.executeLogin(email, password);
            TestContext.setAuthToken(token);
        }
        return token;
    }
}