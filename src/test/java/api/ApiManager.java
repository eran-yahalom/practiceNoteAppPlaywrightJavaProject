package api;

import com.github.javafaker.Faker;
import org.testng.Assert;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.GeneratorUtils;

import java.util.HashMap;
import java.util.Map;

public class AuthApi {
    private static final String BASE_URL = "https://api.eventhub.rahulshettyacademy.com";
    private static final String LOGIN_URL = "/api/auth/login";
    private static final String EVENTS_URL = "/api/events";

    public Response login(String email, String password) {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("email", email);
        credentials.put("password", password);

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(credentials)
                .when()
                .post(LOGIN_URL)
                .then()
                .extract()
                .response();

        // בדיקה שה-Response עצמו וגוף התשובה אינם ריקים
        Assert.assertNotNull(response, "Response object is null!");

        return response;
    }

    public Response getAllEvents(String authToken) {
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + authToken)
                .when()
                .get(EVENTS_URL)
                .then()
                .log().all()
                .extract()
                .response();

        // בדיקה שהתשובה אינה ריקה וסטטוס הקוד תקין (200 OK)
        Assert.assertNotNull(response, "Response object is null!");
        Assert.assertEquals(response.getStatusCode(), 200, "Failed to fetch events, status code is not 200!");

        return response;
    }

    public Response createEvent(String authToken) {
        Map<String, Object> eventDetails = new HashMap<>();
        eventDetails.put("title", GeneratorUtils.company());
        eventDetails.put("description", GeneratorUtils.company());

        eventDetails.put("category", GeneratorUtils.company());
        eventDetails.put("venue", "Bangalore International Centre");

        eventDetails.put("city", GeneratorUtils.company());
        eventDetails.put("eventDate", "2027-06-15T09:00:00.000Z");

        eventDetails.put("price", 111);
        eventDetails.put("totalSeats", 55);
        eventDetails.put("imageUrl", "https://example.com/banner.jpg");


        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + authToken) // שליחת הטוקן המלא בפורמט הנדרש
                .body(eventDetails)
                .when()
                .post(EVENTS_URL)
                .then()
                .log().all() // מדפיס את הבקשה והתשובה לקונסולה לצרכי דיבאג
                .extract()
                .response();

        // אימות שהתקבל סטטוס 201 (Created) בהצלחה
        Assert.assertNotNull(response, "Response object is null!");
        Assert.assertEquals(response.getStatusCode(), 201, "Failed to create event! Status code is not 201.");

        return response;
    }

    public Response deleteEvent(String authToken, int eventId) {
        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + authToken)
                .when()
                .delete(EVENTS_URL + "/" + eventId) // שולח בקשת DELETE לנתיב /api/events/{id}
                .then()
                .log().all()
                .extract()
                .response();

        // אימות שהמחיקה הצליחה (סטטוס 200 או 204 בהתאם לשרת)
        Assert.assertNotNull(response, "Response object is null!");
        Assert.assertEquals(response.getStatusCode(), 200, "Failed to delete event! Status code is not 200.");

        return response;
    }

    public String getLoginToken(String email, String password) {
        Response response = login(email, password);
        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token, "Token is null!");
        Assert.assertFalse(token.trim().isEmpty(), "Token is empty!");

        return token;
    }

    public Map<String, String> getAllEventsMap(String token) {
        Map<String, String> eventsData = new HashMap<>();
        Response response = getAllEvents(token);
        eventsData.put("total", String.valueOf(response.jsonPath().getInt("pagination.total")));
        eventsData.put("page", String.valueOf(response.jsonPath().getInt("pagination.page")));

        return eventsData;

    }

    public Map<String, Object> createNewEvent(String token) {
        Map<String, Object> eventsData = new HashMap<>();
        Response response = createEvent(token);
        eventsData.put("eventId", response.jsonPath().getInt("data.id"));
        eventsData.put("eventTitle", response.jsonPath().getString("data.title"));

        return eventsData;

    }

    public Map<String, Object> deleteAnEvent(String token,int eventId) {
        Map<String, Object> eventsData = new HashMap<>();
        Response response = deleteEvent(token,eventId);
        eventsData.put("success", response.jsonPath().getString("success"));
        eventsData.put("message", response.jsonPath().getString("message"));

        return eventsData;

    }
}