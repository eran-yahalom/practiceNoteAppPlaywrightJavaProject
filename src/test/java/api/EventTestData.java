package api;

import utils.GeneratorUtils;

import java.util.HashMap;
import java.util.Map;

public class EventTestData {

    public static Map<String, Object> getUserCredentials(String userName, String mail, String password) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", userName);
        payload.put("email", mail);
        payload.put("password", password);

        return payload;
    }

    public static Map<String, Object> getUserRegisteredCredentials(String mail, String password) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("email", mail);
        payload.put("password", password);

        return payload;
    }

    public static Map<String, Object> generateNewNote(String title, String description, String category) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", title);
        payload.put("description", description);
        payload.put("category", category);

        return payload;
    }

    public static Map<String, Object> updateUserProfileData(String name, String phone, String company) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        payload.put("phone", phone);
        payload.put("company", company);

        return payload;
    }

    public static Map<String, Object> generateForgotPasswordLinkData(String email) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("email", email);

        return payload;
    }

    public static Map<String, Object> verifyResetPasswordsToken(String mailToken) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("token", mailToken);

        return payload;
    }

    public static Map<String, Object> verifyResetPasswordWithEmailToken(String mailToken, String password) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("token", mailToken);
        payload.put("newPassword", password);

        return payload;
    }

    public static Map<String, Object> verifyChangPassword(String oldPassword, String newPassword) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("currentPassword", oldPassword);
        payload.put("newPassword", newPassword);

        return payload;
    }

    public static Map<String, Object> getNoteDetailsById(String noteId) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("id", noteId);

        return payload;
    }

    public static Map<String, Object> updateNote(String title, String description, boolean isCompleted, String category) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", title);
        payload.put("description", description);
        payload.put("completed", isCompleted);
        payload.put("category", category);

        return payload;
    }

    public static Map<String, Object> updateNoteCompletedField(boolean isCompleted) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("completed", isCompleted);

        return payload;
    }
}