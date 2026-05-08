package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.List;
import java.util.Map;

public class FilterPage extends BasePage {

    private static final By FILTER_4K_OPTION = AppiumBy.androidUIAutomator("new UiSelector().text(\"4K\")");
    private static final By SHOW_PRODUCTS_BUTTON = AppiumBy.id("apply");

    public void select4KOption() {
        scrollTo(FILTER_4K_OPTION);

        WebElement target = findFirstDisplayed(
                By.xpath("//*[@text='4K']/ancestor::*[@clickable='true'][1]"),
                By.xpath("//*[@text='4K']/following::*[@checkable='true'][1]"),
                By.xpath("//*[@text='4K']")
        );

        if (target == null) {
            throw new AssertionError("4K filtresi için tıklanabilir element bulunamadı.");
        }

        try {
            waitForClickable(target).click();
        } catch (Exception clickError) {
            tapWithGesture(target);
        }
    }

    private WebElement findFirstDisplayed(By... locators) {
        for (By locator : locators) {
            List<WebElement> matches = driver.findElements(locator);
            for (WebElement match : matches) {
                try {
                    if (match.isDisplayed()) {
                        return match;
                    }
                } catch (Exception ignored) {
                }
            }
        }
        return null;
    }

    private void tapWithGesture(WebElement element) {
        if (!(element instanceof RemoteWebElement remoteElement)) {
            throw new RuntimeException("Element RemoteWebElement tipinde değil.");
        }

        String elementId = remoteElement.getId();
        if (elementId == null || elementId.isBlank()) {
            throw new RuntimeException("Element için elementId alınamadı.");
        }

        driver.executeScript("mobile: clickGesture", Map.of("elementId", elementId));
    }

    public void tapShowProductsButton() {
        click(SHOW_PRODUCTS_BUTTON);
    }
}