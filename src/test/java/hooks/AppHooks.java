package hooks;

import api.ApiManager;
import com.microsoft.playwright.Page;
import configurations.EnvManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import utils.*;

import java.util.ArrayList;
import java.util.List;

public class AppHooks {

    @Before("@ui")
    public void setUpUI() {
        String browser = ConfigReader.getProperty("browser");
        DriverFactory.initDriver(browser != null ? browser : "chromium");

        Page page = DriverFactory.getPage();
        if (page == null) {
            throw new IllegalStateException("Playwright Page was not initialized in DriverFactory");
        }

        // חסימת דומיינים של פרסומות (כמו Google Vignette / AdSense) לפני הניווט לעמוד
        blockAds(page);

        ApiManager apiManager = new ApiManager();

        String fullName = GeneratorUtils.generateFullName();
        String mail = GeneratorUtils.generateEmail();
        String password = GeneratorUtils.generatePassword();

        String user_id = apiManager.executeGenerateNewUser(fullName, mail, password);
        String token = ApiUtils.ensureAuthToken(apiManager, mail, password);
        TestContext.setUserId(user_id);
        TestContext.setUserEmail(mail);
        TestContext.setUserPassword(password);
        TestContext.setAuthToken(token);
        TestContext.setUserFullName(fullName);

        if (user_id != null && !user_id.isBlank()) {
            page.navigate(EnvManager.get().getUrl());
        }

        System.out.println("Playwright initialized and payment link generated in @Before(@ui)! Thread: "
                + Thread.currentThread().getId());
    }

    // מתודת עזר לחסימת בקשות רשת של פרסומות עבור ה-Page הנוכחי
    private void blockAds(Page page) {
        page.route("**/*", route -> {
            String url = route.request().url();
            if (url.contains("googlesyndication.com")
                    || url.contains("doubleclick.net")
                    || url.contains("googletagmanager.com")
                    || url.contains("googleadservices.com")
                    || url.contains("adservice.google.")) {
                route.abort();
            } else {
                route.resume();
            }
        });
    }

    @After(value = "@api or @ui", order = 30)
    public void cleanUpCreatedNotes() {
        String token = TestContext.getAuthToken();
        if (token == null || token.isBlank()) {
            return;
        }

        List<String> noteIds = new ArrayList<>(TestContext.getCreatedNoteIds());
        Object singleNoteId = TestContext.get("noteId");
        if (singleNoteId != null && !noteIds.contains(singleNoteId.toString())) {
            noteIds.add(singleNoteId.toString());
        }

        if (!noteIds.isEmpty()) {
            ApiManager apiManager = new ApiManager();
            for (String noteId : noteIds) {
                apiManager.safeDeleteNote(token, noteId);
            }
        }
    }

    @After(order = 22)
    public void attachContextSummaryOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            StringBuilder details = new StringBuilder();
            details.append("Scenario: ").append(scenario.getName()).append("\n");
            details.append("User Email: ").append(TestContext.getUserEmail()).append("\n");
            details.append("User ID: ").append(TestContext.getUserId()).append("\n");
            details.append("Note ID: ").append(TestContext.get("noteId")).append("\n");
            details.append("Created Note IDs: ").append(TestContext.getCreatedNoteIds()).append("\n");
            details.append("Error Status: ").append(TestContext.get("errorStatus")).append("\n");
            details.append("Error Message: ").append(TestContext.get("errorMessage"));

            Allure.addAttachment(
                    "TestContext Failure Details",
                    "text/plain",
                    details.toString()
            );
        }
    }

    @After(value = "@ui", order = 20)
    public void tearDownUI() {
        DriverFactory.quitDriver();
    }

    @After(order = 10)
    public void tearDownContext() {
        TestContext.clear();
    }
}