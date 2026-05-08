package stepdefinitions;

import base.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.ConfigReader;

import java.util.HashMap;
import java.util.Map;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        Map<String, String> params = new HashMap<>();

        params.put("deviceName", getProperty("deviceName", "device.name"));
        params.put("udid", getProperty("udid", "udid"));
        params.put("platformVersion", getProperty("platformVersion", "platform.version"));
        params.put("automationName", getProperty("automationName", "automation.name"));
        params.put("appPackage", getProperty("appPackage", "app.package"));
        params.put("appActivity", getProperty("appActivity", "app.activity"));
        String appPath = System.getProperty("appPath");

        if (appPath != null) {
            params.put("appPath", appPath);
        }
        DriverManager.createDriver(params);
    }

    private String getProperty(String systemKey, String configKey) {
        return System.getProperty(systemKey, ConfigReader.get(configKey));
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.isDriverInitialized()) {
            byte[] screenshot =
                    ((TakesScreenshot) DriverManager.getDriver())
                            .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }
        DriverManager.quitDriver();
    }
}