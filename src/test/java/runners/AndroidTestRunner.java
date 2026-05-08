package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/android-report.html",
                "json:target/cucumber-reports/android-report.json"
        }
)
public class AndroidTestRunner extends AbstractTestNGCucumberTests {
}