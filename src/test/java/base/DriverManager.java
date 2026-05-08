package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigReader;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class DriverManager {

    private static AndroidDriver driver;

    private DriverManager() {
    }

    public static void createDriver(Map<String, String> params) {
        try {
            AppiumServerManager.startServer();

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setDeviceName(params.get("deviceName"));
            options.setUdid(params.get("udid"));
            options.setPlatformVersion(params.get("platformVersion"));
            options.setAutomationName(params.getOrDefault("automationName", "UiAutomator2"));
            options.setAppPackage(params.get("appPackage"));
            options.setAppActivity(params.get("appActivity"));
            options.autoGrantPermissions();
            options.setNoReset(Boolean.parseBoolean(ConfigReader.get("no.reset")));

            if (params.containsKey("appPath")) {
                options.setApp(System.getProperty("user.dir") + "/" + params.get("appPath"));
            }

            driver = new AndroidDriver(new URL(ConfigReader.get("appium.server.url")), options);
            driver.manage()
                    .timeouts()
                    .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait")));

        } catch (MalformedURLException e) {
            AppiumServerManager.stopServer();
            throw new RuntimeException("Gecersiz Appium Server URL: " + ConfigReader.get("appium.server.url"), e);
        } catch (RuntimeException e) {
            AppiumServerManager.stopServer();
            throw e;
        }
    }

    public static AndroidDriver getDriver() {
        if (driver == null) {
            throw new RuntimeException("Driver baslatilamadi.");
        }

        return driver;
    }

    public static boolean isDriverInitialized() {
        return driver != null;
    }

    public static void quitDriver() {
        try {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        } finally {
            AppiumServerManager.stopServer();
        }
    }
}
