package step_definitions;

import api.ApiManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Components.NoteCardComponent;
import utils.TestContext;

import java.util.Map;

public class APIStepDefinition {
    private final ApiManager apiManager = new ApiManager();
    private Map<String, Object> apiData;
    NoteCardComponent noteCardComponent = new NoteCardComponent();

    @Given("an existing note is created via API")
    public void anExistingNoteIsCreatedViaApi() {
        String token = TestContext.getAuthToken();
        Assert.assertNotNull(token, "authToken is null in TestContext. Check @Before(@api) hook.");

        Map<String, Object> createdNote = apiManager.executeCreateNote(token);
        Assert.assertFalse(createdNote.isEmpty(), "Failed to create prerequisite note via API");
        Assert.assertNotNull(createdNote.get("noteId"), "Created noteId is null");

        TestContext.save("noteId", createdNote.get("noteId"));
        TestContext.save("apiNoteTitle", createdNote.get("title"));
        TestContext.save("apiNoteDescription", createdNote.get("description"));
    }

    @When("API creates a new note")
    public void apiCreatesNewNote() {
        apiData = apiManager.executeCreateNote(TestContext.getAuthToken());
        Assert.assertFalse(apiData.isEmpty());

        TestContext.save("apiNoteTitle", apiData.get("title"));
        TestContext.save("apiNoteDescription", apiData.get("description"));
        TestContext.save("noteId", apiData.get("noteId"));

        Assert.assertEquals(apiData.get("userId"), TestContext.getUserId());
    }

    @And("API performs logout successfully")
    public void logoutSuccessfullyViaApi() {
        apiData = apiManager.executeLogoutUser(TestContext.getAuthToken());
        Assert.assertFalse(apiData.isEmpty());

        Assert.assertEquals(apiData.get("message"), "User has been successfully logged out");
    }

    @When("API gets incorrect {string} or {string} details")
    public void apiGetsIncorrectCredentials(String email, String password) {

        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.generateLogin(email, password));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API gets incorrect {string} or {string} or {string} details")
    public void apiGetIncorrectRegistrationData(String fullName, String email, String password) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.generateNewUser(fullName, email, password));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API updates user profile with incorrect {string} or {string} or {string} details")
    public void apiUpdatesIncorrectUserProfileDetails(String fullName, String phone, String company) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.updateUserProfile(TestContext.getAuthToken(), fullName, phone, company));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API Sends a password reset link to the user's email address {string}")
    public void sendResetPasswordLinkToInvalidEmailAddress(String email) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.sendPasswordResetLinkToMail(email));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API Verify that the provided password reset invalid token {string}")
    public void resetPasswordWithInvalidMailToken(String emailToken) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.verifyResetPasswordToken(emailToken));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API Reset a user's password with a invalid mail token {string} and a invalid password {string}")
    public void resetPasswordWithInvalidMailToken(String emailToken, String password) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.resetPasswordFromMailToken(emailToken, password));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API changes password with invalid old {string} and a invalid new {string} password")
    public void chanePasswordWithInvalidDetails(String oldPassword, String newPassword) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.changePasswordByAPI(TestContext.getAuthToken(), oldPassword, newPassword));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API Log out the currently authenticated user by invalid token {string}")
    public void logoutWithInvalidToken(String token) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.generateLogOutUser(token));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API deletes the authenticated user account invalid token {string}")
    public void deleteAccountFromApi(String token) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.deleteUserAccount(token));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API Creates a new note with the invalid title {string},description {string},category {string} and user id.")
    public void deleteAccountFromApi(String title, String description, String category) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.generateNewNote(TestContext.getAuthToken(), title, description, category));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API Retrieve a list of notes for the authenticated user by invalid token {string}")
    public void getAllNotesByInvalidToken(String authToken) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.getAllNotes(authToken));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API Retrieve a note by invalid note id {string}")
    public void getNoteByInvalidNoteId(String noteId) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.getNoteDetailsByNoteId(TestContext.getAuthToken(), noteId));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @When("API updates an existing note with invalid title {string} description {string} completed {word} or category {string}")
    public void updateExistingNoteWithInvalidDetails(
            String title,
            String description,
            String isCompleted,
            String category) {

        boolean completed = Boolean.parseBoolean(isCompleted.trim());

        Map<String, Object> actualError = apiManager.executeFailedApi(() ->
                apiManager.updateNoteDetails(
                        TestContext.getAuthToken(),
                        TestContext.get("noteId").toString(),
                        title,
                        description,
                        completed,
                        category));

        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }


    @When("API gets incorrect auth token {string}")
    public void apiGetsIncorrectAuthToken(String authToken) {
        Map<String, Object> actualError = apiManager.executeFailedApi(() -> apiManager.getUserProfileData(authToken));
        Assert.assertFalse(actualError.isEmpty());
        TestContext.save("errorMessage", actualError.get("message"));
        TestContext.save("errorStatus", actualError.get("status"));
    }

    @Then("API get {string} error status")
    public void getCorrectErrorStatus(String errorStatus) {
        Assert.assertEquals(errorStatus, TestContext.get("errorStatus"));
    }

    @Then("API get {string} error message")
    public void getCorrectErrorMessage(String errorMessage) {
        Assert.assertEquals(errorMessage, TestContext.get("errorMessage"));
    }

    @And("API gets user profile")
    public void apiGetsUserProfile() {
        apiData = apiManager.executeGetUserProfile(TestContext.getAuthToken());
        Assert.assertFalse(apiData.isEmpty());

        TestContext.save("userId", apiData.get("userId"));
        TestContext.save("userEmail", apiData.get("userEmail"));
        TestContext.save("userName", apiData.get("userName"));
    }

    @And("API gets user profile details are correct")
    public void apiGetsCorrectUserProfileDetails() {
        Assert.assertEquals(TestContext.get("userId").toString(), TestContext.getUserId());
        Assert.assertEquals(TestContext.get("userEmail").toString(), TestContext.getUserEmail());
        Assert.assertEquals(TestContext.get("userName").toString(), TestContext.getUserFullName());
    }

    @And("API updates user profile")
    public void apiUpdatesUserProfile() {
        apiData = apiManager.executeUpdateUserProfileData(TestContext.getAuthToken());
        Assert.assertFalse(apiData.isEmpty());

        TestContext.save("userId", apiData.get("userId"));
        TestContext.save("userEmail", apiData.get("userEmail"));
        TestContext.save("userName", apiData.get("userName"));
        TestContext.save("userPhone", apiData.get("userPhone"));
        TestContext.save("userCompany", apiData.get("userCompany"));
    }

    @And("API generates reset password link")
    public void apiGeneratesResetPasswordLink() {
        apiData = apiManager.executeUGeneratePasswordLink();
        Assert.assertFalse(apiData.isEmpty());
        TestContext.save("message", apiData.get("message"));
    }

    @And("API reset password link was generated successfully")
    public void apiLinkWasGeneratedSuccessfully() {
        Assert.assertEquals(TestContext.get("message"), "Password reset link successfully sent to " + TestContext.getUserEmail() + ". Please verify by clicking on the given link");
    }

    @And("API verify reset password token")
    public void verifyResetPasswordToken() {
        String getResetPasswordCodeFromDB = "222222";
        apiData = apiManager.executeVerifyResetPasswordToken(getResetPasswordCodeFromDB);
        Assert.assertFalse(apiData.isEmpty());
        TestContext.save("message", apiData.get("message"));
    }

    @And("API verify reset password token was generated successfully")
    public void apiVerifyResetPasswordTokenGeneratedSuccessfully() {
        Assert.assertEquals(TestContext.get("message"), "Password reset link successfully sent to " + TestContext.getUserEmail() + ". Please verify by clicking on the given link");
    }

    @And("API gets all notes")
    public void getAllNotes() {
        apiData = apiManager.executeGetAllNotes(TestContext.getAuthToken());
        Assert.assertFalse(apiData.isEmpty());
        TestContext.save("message", apiData.get("message"));
    }

    @And("API verify all notes were received successfully")
    public void allNotesReceivedSuccessfully() {
        Assert.assertEquals(TestContext.get("message"), "Notes successfully retrieved");
    }

    @And("API verify note was received successfully")
    public void noteReceivedSuccessfully() {
        Assert.assertEquals(TestContext.get("noteMessageFromAPI"), "Note successfully retrieved");
        Assert.assertEquals(TestContext.get("noteIdFromAPI"), TestContext.get("noteId").toString());
        Assert.assertEquals(TestContext.get("userIdFromAPI"), TestContext.getUserId());
        Assert.assertEquals(TestContext.get("apiNoteTitle"), noteCardComponent.getNoteTitle());
        Assert.assertEquals(TestContext.get("apiNoteDescription"), noteCardComponent.getNoteDescription());
    }

    @And("API verify user do not have notes")
    public void userDoNotHaveNotes() {
        Assert.assertEquals(TestContext.get("message"), " No notes found");
    }

    @And("API gets note details by note id")
    public void getNoteDetailsByNoteId() {
        apiData = apiManager.executeGetNoteByNoteId(TestContext.getAuthToken(), TestContext.get("noteId").toString());
        Assert.assertFalse(apiData.isEmpty());
        TestContext.save("noteMessageFromAPI", apiData.get("message"));
        TestContext.save("noteIdFromAPI", apiData.get("noteId"));
        TestContext.save("userIdFromAPI", apiData.get("userId"));
    }

    @And("API updates the note with new data")
    public void apiUpdatesNote() {
        apiData = apiManager.executeUpdateNote(TestContext.getAuthToken(),
                TestContext.get("noteId").toString(), TestContext.get("apiNoteTitle").toString(),
                TestContext.get("updateApiDescription").toString(), (Boolean) TestContext.get("updateApiIsCompleted"),
                TestContext.get("updateApiCategory").toString()
        );
        Assert.assertNotNull(apiData, "api returns empty");
        TestContext.save("updated_api_title", apiData.get("title"));
        TestContext.save("updated_api_description", apiData.get("description"));
        TestContext.save("updated_api_category", apiData.get("category"));
        TestContext.save("updated_api_completed", apiData.get("completed"));
    }

    @Then("API was updated successfully")
    public void apiWasUpdatedSuccessfully() {
        Assert.assertEquals(TestContext.get("updated_api_title").toString(), noteCardComponent.getNoteTitle());
        Assert.assertEquals(TestContext.get("updated_api_description").toString(), noteCardComponent.getNoteDescription());
        Assert.assertEquals(Boolean.parseBoolean((String) TestContext.get("updated_api_completed"))
                , noteCardComponent.isCompletedCheckBoxChecked());
        Assert.assertEquals(TestContext.get("updated_api_category").toString(), noteCardComponent.getNoteCategory());
    }

    @And("API updates note completed field with value {word}")
    public void updateNoteCompletedField(String isCompleted) {
        boolean completed = Boolean.parseBoolean(isCompleted);
        apiData = apiManager.executeUpdateCompletedNote(TestContext.getAuthToken(), TestContext.get("noteId").toString(), completed);
        Assert.assertFalse(apiData.isEmpty());
        TestContext.save("completed", apiData.get("completed"));
    }

    @Then("API completed field was updated successfully to {word}")
    public void noteCompletedWasEditedSuccessfully(String isCompleted) {
        boolean completed = Boolean.parseBoolean(isCompleted);
        Assert.assertEquals(Boolean.parseBoolean((String) TestContext.get("completed")), noteCardComponent.isCompletedCheckBoxChecked());
        Assert.assertEquals(completed, noteCardComponent.isCompletedCheckBoxChecked());
    }

    @And("API deletes the note")
    public void apiDeletesTheNote() {
        apiData = apiManager.executeDeleteNote(TestContext.getAuthToken(), TestContext.get("noteId").toString());
        Assert.assertFalse(apiData.isEmpty());
    }

    @And("API deletes the user account")
    public void apiDeletesUserAccount() {
        apiData = apiManager.executeDeleteAccount(TestContext.getAuthToken());
        Assert.assertFalse(apiData.isEmpty());
    }

    @Then("a valid payment link is generated successfully")
    public void verifyPaymentLinkGenerated() {
        String paymentLink = (String) apiData.get("paymentPageLink");
        Assert.assertNotNull(paymentLink, "Payment page link is null!");
        Assert.assertFalse(paymentLink.trim().isEmpty(), "Payment page link is empty!");
    }

    @Then("a validation error response is returned successfully")
    public void apiReturnsErrorCode() {
        String paymentLink = (String) apiData.get("paymentPageLink");
        Assert.assertNull(paymentLink, "Payment page link is NOT null!");
    }
}