package api;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.GeneratorUtils;
import utils.TestContext;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static api.apiHeader.*;

public class ApiManager {
    private static final String BASE_URL = "https://practice.expandtesting.com/notes/";
    private static final String REGISTER = "api/users/register";
    private static final String LOGIN = "api/users/login";
    private static final String CREATE_NEW_NOTE = "api/notes";
    private static final String LOGOUT = "api/users/logout";
    private static final String PROFILE = "api/users/profile";
    private static final String FORGOT_PASSWORD = "api/users/forgot-password";
    private static final String VERIFY_RESET_PASSWORD_TOKEN = "api/users/verify-reset-password-token";
    private static final String GET_ALL_NOTES = "api/notes";
    private static final String DELETE_ACCOUNT = "api/users/delete-account";
    private static final String RESET_PASSWORD = "api/users/reset-password";
    private static final String CHANGE_PASSWORD = "api/users/change-password";

    public Response generateNewUser(String userName, String mail, String password) {
        Map<String, Object> payload = EventTestData.getUserCredentials(userName, mail, password);

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post(REGISTER)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response generateLogin(String mail, String password) {
        Map<String, Object> payload = EventTestData.getUserRegisteredCredentials(mail, password);

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post(LOGIN)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response generateNewNote(String token, String title, String description, String category) {
        Map<String, Object> payload = EventTestData.generateNewNote(title, description, category);

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(token))
                .body(payload)
                .when()
                .post(CREATE_NEW_NOTE)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response generateLogOutUser(String token) {

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(token))
                .when()
                .delete(LOGOUT)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response getUserProfileData(String token) {

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(token))
                .when()
                .get(PROFILE)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response updateUserProfile(String token, String name, String phone, String company) {
        Map<String, Object> payload = EventTestData.updateUserProfileData(name, phone, company);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(token))
                .body(payload)
                .when()
                .patch(PROFILE)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response updateNoteDetails(String token, String noteId, String title, String description, boolean isCompleted, String category) {
        Map<String, Object> payload = EventTestData.updateNote(title, description, isCompleted, category);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(token))
                .body(payload)
                .when()
                .put(GET_ALL_NOTES + "/" + noteId)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response sendPasswordResetLinkToMail(String mail) {
        Map<String, Object> payload = EventTestData.generateForgotPasswordLinkData(mail);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getBasicHeader())
                .body(payload)
                .when()
                .post(FORGOT_PASSWORD)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response resetPasswordFromMailToken(String mailToken, String password) {
        Map<String, Object> payload = EventTestData.verifyResetPasswordWithEmailToken(mailToken, password);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getBasicHeader())
                .body(payload)
                .when()
                .post(RESET_PASSWORD)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response changePasswordByAPI(String authToken, String currentPassword, String newPassword) {
        Map<String, Object> payload = EventTestData.verifyChangPassword(currentPassword, newPassword);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(authToken))
                .body(payload)
                .when()
                .post(CHANGE_PASSWORD)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response verifyResetPasswordToken(String mailCode) {
        Map<String, Object> payload = EventTestData.verifyResetPasswordsToken(mailCode);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader())
                .body(payload)
                .when()
                .post(VERIFY_RESET_PASSWORD_TOKEN)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response getAllNotes(String authToken) {

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(authToken))
                .when()
                .get(GET_ALL_NOTES)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response getNoteDetailsByNoteId(String authToken, String noteId) {
        Map<String, Object> payload = EventTestData.getNoteDetailsById(noteId);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(authToken))
                .when()
                .get(GET_ALL_NOTES + "/" + noteId)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response updateNoteCompletedField(String authToken, String noteId, boolean isComplete) {
        Map<String, Object> payload = EventTestData.updateNoteCompletedField(isComplete);
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(authToken))
                .body(payload)
                .when()
                .get(GET_ALL_NOTES + "/" + noteId)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response deleteNote(String authToken, String noteId) {

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(authToken))
                .when()
                .delete(GET_ALL_NOTES + "/" + noteId)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");
        Assert.assertEquals(response.statusCode(), 200);

        return response;
    }

    public Response deleteUserAccount(String authToken) {

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .headers(getHeader(authToken))
                .when()
                .delete(DELETE_ACCOUNT)
                .then()
                .extract()
                .response();

        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public void safeDeleteNote(String authToken, String noteId) {
        if (authToken == null || authToken.isBlank() || noteId == null || noteId.isBlank()) {
            return;
        }
        try {
            Response response = RestAssured
                    .given()
                    .baseUri(BASE_URL)
                    .headers(getHeader(authToken))
                    .when()
                    .delete(GET_ALL_NOTES + "/" + noteId)
                    .then()
                    .extract()
                    .response();

            int status = response.statusCode();
            if (status != 200 && status != 404) {
                System.out.println("Cleanup warning: failed to delete note " + noteId + ", status: " + status);
            }
        } catch (Exception e) {
            System.out.println("Cleanup exception while deleting note " + noteId + ": " + e.getMessage());
        }
    }

    public String executeGenerateNewUser(String userName, String mail, String password) {
        Response response = generateNewUser(userName, mail, password);
        Assert.assertEquals(response.statusCode(), 201);
        return response.jsonPath().getString("data.id");
    }

    public String executeLogin(String mail, String password) {
        Response response = generateLogin(mail, password);
        Assert.assertEquals(response.statusCode(), 200);
        return response.jsonPath().getString("data.token");
    }

    public Map<String, Object> executeFailedApi(String mail, String password) {
        Map<String, Object> apiErrorData = new HashMap<>();
        Response response = generateLogin(mail, password);
        apiErrorData.put("status", response.jsonPath().getString("status"));
        apiErrorData.put("message", response.jsonPath().getString("message"));
        return apiErrorData;
    }

    public Map<String, Object> executeCreateNote(String token) {
        Map<String, Object> newNoteData = new HashMap<>();
        Response response = generateNewNote(token, GeneratorUtils.generateTitle(),
                GeneratorUtils.generateDescription(), GeneratorUtils.generateCategory());
        Assert.assertEquals(response.statusCode(), 200);

        newNoteData.put("noteId", response.jsonPath().getString("data.id"));
        newNoteData.put("userId", response.jsonPath().getString("data.user_id"));
        newNoteData.put("title", response.jsonPath().getString("data.title"));
        newNoteData.put("description", response.jsonPath().getString("data.description"));
        newNoteData.put("category", response.jsonPath().getString("data.category"));
        newNoteData.put("created_at", response.jsonPath().getString("data.created_at"));
        return newNoteData;
    }

    public Map<String, Object> executeLogoutUser(String token) {
        Map<String, Object> logoutData = new HashMap<>();
        Response response = generateLogOutUser(token);
        Assert.assertEquals(response.statusCode(), 200);
        logoutData.put("message", response.jsonPath().getString("message"));
        return logoutData;
    }

    public Map<String, Object> executeGetUserProfile(String token) {
        Map<String, Object> profileData = new HashMap<>();
        Response response = getUserProfileData(token);
        Assert.assertEquals(response.statusCode(), 200);
        profileData.put("userId", response.jsonPath().getString("data.id"));
        profileData.put("userEmail", response.jsonPath().getString("data.email"));
        profileData.put("userName", response.jsonPath().getString("data.name"));

        return profileData;
    }

    public Map<String, Object> executeUpdateUserProfileData(String token) {
        Map<String, Object> profileData = new HashMap<>();
        Response response = updateUserProfile(token, GeneratorUtils.generateFullName(),
                GeneratorUtils.generatePhoneNumber(), GeneratorUtils.generateCompany());
        Assert.assertEquals(response.statusCode(), 200);
        profileData.put("userId", response.jsonPath().getString("data.id"));
        profileData.put("userEmail", response.jsonPath().getString("data.email"));
        profileData.put("userName", response.jsonPath().getString("data.name"));
        profileData.put("userPhone", response.jsonPath().getString("data.phone"));
        profileData.put("userCompany", response.jsonPath().getString("data.company"));

        return profileData;
    }

    public Map<String, Object> executeUGeneratePasswordLink() {
        Map<String, Object> profileData = new HashMap<>();
        Response response = sendPasswordResetLinkToMail(TestContext.getUserEmail());
        Assert.assertEquals(response.statusCode(), 200);
        profileData.put("success", response.jsonPath().getString("success"));
        profileData.put("status", response.jsonPath().getString("status"));
        profileData.put("message", response.jsonPath().getString("message"));

        return profileData;
    }

    public Map<String, Object> executeVerifyResetPasswordToken(String mailCode) {
        Map<String, Object> profileData = new HashMap<>();
        Response response = verifyResetPasswordToken(mailCode);
        Assert.assertEquals(response.statusCode(), 200);
        profileData.put("success", response.jsonPath().getString("success"));
        profileData.put("status", response.jsonPath().getString("status"));
        profileData.put("message", response.jsonPath().getString("message"));

        return profileData;
    }

    public Map<String, Object> executeResetPasswordFromMailToken(String mailToken, String password) {
        Map<String, Object> profileData = new HashMap<>();
        Response response = resetPasswordFromMailToken(mailToken, password);
        Assert.assertEquals(response.statusCode(), 200);
        profileData.put("success", response.jsonPath().getString("success"));
        profileData.put("status", response.jsonPath().getString("status"));
        profileData.put("message", response.jsonPath().getString("message"));

        return profileData;
    }

    public Map<String, Object> executeGetAllNotes(String authToken) {
        Map<String, Object> profileData = new HashMap<>();
        Response response = getAllNotes(authToken);
        Assert.assertEquals(response.statusCode(), 200);
        profileData.put("success", response.jsonPath().getString("success"));
        profileData.put("status", response.jsonPath().getString("status"));
        profileData.put("message", response.jsonPath().getString("message"));
        //response.jsonPath().getString("data[0].id") -get first note id

        return profileData;
    }

    public Map<String, Object> executeGetNoteByNoteId(String authToken, String noteId) {
        Map<String, Object> profileData = new HashMap<>();
        Response response = getNoteDetailsByNoteId(authToken, noteId);
        Assert.assertEquals(response.statusCode(), 200);
        profileData.put("message", response.jsonPath().getString("message"));
        profileData.put("noteId", response.jsonPath().getString("data.id"));
        profileData.put("userId", response.jsonPath().getString("data.user_id"));

        return profileData;
    }

    public Map<String, Object> executeUpdateNote(String token, String noteId, String title, String description, boolean isCompleted, String category) {
        Map<String, Object> noteNewData = new HashMap<>();
        Response response = updateNoteDetails(token, noteId, title, description, isCompleted, category);
        Assert.assertEquals(response.statusCode(), 200);

        noteNewData.put("message", response.jsonPath().getString("message"));
        noteNewData.put("noteId", response.jsonPath().getString("data.id"));
        noteNewData.put("title", response.jsonPath().getString("data.title"));
        noteNewData.put("description", response.jsonPath().getString("data.description"));
        noteNewData.put("completed", response.jsonPath().getString("data.completed"));
        noteNewData.put("category", response.jsonPath().getString("data.category"));
        noteNewData.put("userId", response.jsonPath().getString("data.user_id"));

        return noteNewData;
    }

    public Map<String, Object> executeUpdateCompletedNote(String token, String noteId, boolean isCompleted) {
        Map<String, Object> noteNewData = new HashMap<>();
        Response response = updateNoteCompletedField(token, noteId, isCompleted);
        Assert.assertEquals(response.statusCode(), 200);

        noteNewData.put("message", response.jsonPath().getString("message"));
        noteNewData.put("noteId", response.jsonPath().getString("data.id"));
        noteNewData.put("title", response.jsonPath().getString("data.title"));
        noteNewData.put("description", response.jsonPath().getString("data.description"));
        noteNewData.put("completed", response.jsonPath().getString("data.completed"));
        noteNewData.put("category", response.jsonPath().getString("data.category"));
        noteNewData.put("userId", response.jsonPath().getString("data.user_id"));

        return noteNewData;
    }

    public Map<String, Object> executeDeleteNote(String authToken, String noteId) {
        Map<String, Object> deleteNoteData = new HashMap<>();
        Response response = deleteNote(authToken, noteId);
        deleteNoteData.put("message", response.jsonPath().getString("message"));

        return deleteNoteData;
    }

    public Map<String, Object> executeDeleteAccount(String token) {
        Map<String, Object> deleteAccountData = new HashMap<>();
        Response response = deleteUserAccount(token);
        Assert.assertEquals(response.statusCode(), 200);
        deleteAccountData.put("message", response.jsonPath().getString("message"));

        return deleteAccountData;
    }

    public Map<String, Object> executeFailedApi(Supplier<Response> apiCall) {
        Response response = apiCall.get();
        JsonPath jsonPath = response.jsonPath();

        Map<String, Object> apiErrorData = new LinkedHashMap<>();
        List<String> fields = List.of("status", "message");

        fields.forEach(field -> apiErrorData.put(field, jsonPath.getString(field)));
        apiErrorData.put("httpStatusCode", response.getStatusCode());

        return apiErrorData;
    }

    private String ensureAuthToken() {
        String token = TestContext.getAuthToken();
        if (token == null || token.isBlank()) {
            // בהנחה שיש לך משתמש קבוע/קונפיגורציה או יצירה+התחברות
            token = executeLogin(TestContext.getUserEmail(), TestContext.getUserPassword());
            TestContext.setAuthToken(token);
        }
        return token;
    }
}
