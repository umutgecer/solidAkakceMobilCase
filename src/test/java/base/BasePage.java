package base;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public abstract class BasePage {

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        int timeout = ConfigReader.getInt("explicit.wait.timeout");
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    protected WebElement waitElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void click(By locator) {
        waitForClickable(locator).click();
    }

    protected void sendKeys(By locator, String text) {
        WebElement element = waitElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void pressSearchKey() {
        driver.executeScript("mobile: performEditorAction", Map.of("action", "search"));
    }

    protected WebElement scrollTo(By locator) {
        int maxScrolls = 10;
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            for (int i = 0; i < maxScrolls; i++) {
                List<WebElement> found = driver.findElements(locator);
                if (!found.isEmpty() && found.get(0).isDisplayed()) {
                    return found.get(0);
                }
                swipeDown();
            }
        } finally {
            restoreImplicitWait();
        }
        return driver.findElement(locator);
    }

    protected void scrollAndClick(By locator) {
        int maxScrolls = 10;
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            for (int i = 0; i < maxScrolls; i++) {
                try {
                    WebElement element = driver.findElement(locator);
                    if (element.isDisplayed()) {
                        restoreImplicitWait();
                        waitForClickable(element).click();
                        return;
                    }
                } catch (Exception ignored) {
                }
                swipeDown();
            }
        } finally {
            restoreImplicitWait();
        }
        waitForClickable(locator).click();
    }

    protected void restoreImplicitWait() {
        driver.manage()
                .timeouts()
                .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait")));
    }

    protected void swipeDown() {
        driver.executeScript("mobile: scrollGesture", Map.of(
                "left", 100, "top", 300, "width", 800, "height", 1200,
                "direction", "down", "percent", 0.75
        ));
    }
}