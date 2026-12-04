package step_definitions;

import io.cucumber.java.en.And;
import org.testng.Assert;
import pages.ProfileSettingsPage;
import utils.TestContext;

public class ProfileSettingsStepDefinition {
    ProfileSettingsPage profileSettingsPage = new ProfileSettingsPage();

    @And("profile settings user id is correct")
    public void getProfilePageUserIdData() {
        String userId = profileSettingsPage.getUserIdFieldData();
        Assert.assertEquals(userId, TestContext.getUserId());
    }

    @And("profile settings full name is correct")
    public void getProfilePageFullNameData() {
        String fullName = profileSettingsPage.getUserFullNameFieldData();
        Assert.assertEquals(fullName, TestContext.getUserFullName());
    }

    @And("profile settings email is correct")
    public void getProfilePageEmailData() {
        String email = profileSettingsPage.getUserEmailFieldData();
        Assert.assertEquals(email, TestContext.getUserEmail());
    }

    @And("profile settings company field is empty")
    public void userCompanyFieldIdEmpty() {
        String company = profileSettingsPage.getUserCompanyFieldData();
        Assert.assertTrue(company.isBlank());
    }

    @And("profile settings phone number field is empty")
    public void userPhoneNumberFieldIdEmpty() {
        String phoneFieldData = profileSettingsPage.getUserPhoneFieldData();
        Assert.assertTrue(phoneFieldData.isBlank());
    }

    @And("Api update profile was successful")
    public void apiUpdatesProfileSuccessfully() {
        Assert.assertEquals(TestContext.get("userId").toString(), profileSettingsPage.getUserIdFieldData());
        Assert.assertEquals(TestContext.get("userEmail").toString(), profileSettingsPage.getUserEmailFieldData());
        Assert.assertEquals(TestContext.get("userName").toString(), profileSettingsPage.getUserFullNameFieldData());
        Assert.assertEquals(TestContext.get("userPhone").toString(), profileSettingsPage.getUserPhoneFieldData());
        Assert.assertEquals(TestContext.get("userCompany").toString(), profileSettingsPage.getUserCompanyFieldData());
    }
}
