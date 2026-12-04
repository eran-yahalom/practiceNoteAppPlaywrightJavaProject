package step_definitions;

import io.cucumber.java.en.And;
import org.testng.Assert;
import pages.Components.MyNoteHeaderComponent;

public class MyNoteHeaderStepDefinition {
    MyNoteHeaderComponent myNoteHeaderComponent = new MyNoteHeaderComponent();

    @And("user clicks on my notes link")
    public void clickOnMyNotesLink() {
        Assert.assertTrue(myNoteHeaderComponent.goToHomePage());
    }

    @And("user clicks on profile button")
    public void clickOnProfileButton() {
        Assert.assertTrue(myNoteHeaderComponent.clickOnProfileButton());
    }

    @And("user clicks on logout button")
    public void clickOnLogoutButton() {
        Assert.assertTrue(myNoteHeaderComponent.clickOnLogoutButton());
    }
}
