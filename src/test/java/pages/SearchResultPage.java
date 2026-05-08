package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SearchResultPage extends BasePage {

    private static final By FILTER_BUTTON = AppiumBy.id("filter");
    private static final By SORT_BUTTON = AppiumBy.id("filterSort");
    private static final By HIGHEST_PRICE_OPTION = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.akakce.akakce:id/sort_icon\").instance(2)");
    private static final By PRODUCT_CARD = AppiumBy.id("com.akakce.akakce:id/card");
    private static final By PRODUCT_NAME = AppiumBy.id("com.akakce.akakce:id/name");

    public void tapFilterButton() {
        scrollTo(FILTER_BUTTON).click();
    }

    public void tapSortButton() {
        scrollAndClick(SORT_BUTTON);
    }

    public void selectHighestPriceSort() {
        click(HIGHEST_PRICE_OPTION);
    }

    public void tapProductAtIndex(int index) {
        Set<String> seenProducts = new LinkedHashSet<>();
        String targetName = null;

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            for (int scroll = 0; scroll < 15; scroll++) {
                List<WebElement> cards = driver.findElements(PRODUCT_CARD);
                for (int j = 0; j < cards.size(); j++) {
                    WebElement card = cards.get(j);
                    try {
                        String name = card.findElement(PRODUCT_NAME).getText();

                        if (targetName != null && name.equals(targetName) && j < cards.size() - 1) {
                            restoreImplicitWait();
                            waitForClickable(card).click();
                            return;
                        }

                        if (targetName == null && seenProducts.add(name) && seenProducts.size() == index) {
                            if (j < cards.size() - 1) {
                                restoreImplicitWait();
                                waitForClickable(card).click();
                                return;
                            }
                            targetName = name;
                            break;
                        }
                    } catch (Exception ignored) {
                    }
                }
                swipeDown();
            }
        } finally {
            restoreImplicitWait();
        }
    }
}