package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class SellerPage extends BasePage {

    private static final By GO_TO_SELLER_BUTTON = AppiumBy.accessibilityId("Satıcıya Git");

    public String getGoToSellerButtonContentDesc() {
        return waitElement(GO_TO_SELLER_BUTTON).getAttribute("content-desc");
    }

    public boolean isGoToSellerButtonClickable() {
        return waitForClickable(GO_TO_SELLER_BUTTON).isEnabled();
    }
}