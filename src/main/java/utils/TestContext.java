package utils;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestContext {
    private static final ThreadLocal<String> userId = new ThreadLocal<>();
    private static final ThreadLocal<String> userEmail = new ThreadLocal<>();
    private static final ThreadLocal<String> userPassword = new ThreadLocal<>();
    private static final ThreadLocal<String> authToken = new ThreadLocal<>();
    private static final ThreadLocal<String> userFullName = new ThreadLocal<>();
    private static final ThreadLocal<HashMap<Object, Object>> values = ThreadLocal.withInitial(HashMap::new);

    public static Object save(String key, Object value) {
        values.get().put(key, value);
        return value;
    }

    public static Object get(String key) {
        return values.get().get(key);
    }

    public static String getUserId() {
        return userId.get();
    }

    public static void setUserId(String id) {
        userId.set(id);
    }

    public static String getUserEmail() {
        return userEmail.get();
    }

    public static void setUserEmail(String email) {
        userEmail.set(email);
    }

    public static String getUserPassword() {
        return userPassword.get();
    }

    public static void setUserPassword(String password) {
        userPassword.set(password);
    }

    public static void setAuthToken(String token) {
        authToken.set(token);
    }

    public static String getAuthToken() {
        return authToken.get();
    }




    public static void setUserFullName(String name) {
        userFullName.set(name);
    }

    public static String getUserFullName() {
        return userFullName.get();
    }




    public static void clear() {
        userId.remove();
        userEmail.remove();
        userPassword.remove();
        authToken.remove();
        values.remove();
    }

    public static void addCreatedNoteId(String noteId) {
        if (noteId == null || noteId.isBlank()) {
            return;
        }
        @SuppressWarnings("unchecked")
        List<String> noteIds = (List<String>) values.get().computeIfAbsent("createdNoteIds", k -> new ArrayList<String>());
        if (!noteIds.contains(noteId)) {
            noteIds.add(noteId);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<String> getCreatedNoteIds() {
        Object ids = values.get().get("createdNoteIds");
        return ids instanceof List ? (List<String>) ids : Collections.emptyList();
    }
}