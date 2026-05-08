package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private static final By SEARCH_BOX = AppiumBy.id("searchTextView");

    public void tapSearchBox() {
        click(SEARCH_BOX);
    }

    public void typeSearchQuery(String query) {
        sendKeys(SEARCH_BOX, query);
        pressSearchKey();
    }
}