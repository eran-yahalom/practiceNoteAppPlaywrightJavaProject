package launchers;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"step_definitions", "hooks"},
        plugin = {"pretty", "html:target/cucumber-ui-reports.html","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
        tags = "@forgotPassword"
)
public class ForgotPasswordLauncher extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
