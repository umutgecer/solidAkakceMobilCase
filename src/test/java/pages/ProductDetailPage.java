package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ProductDetailPage extends BasePage {

    private static final By GO_TO_PRODUCT_BUTTON = AppiumBy.id("detailBtnLayout");

    public void tapGoToProduct() {
        click(GO_TO_PRODUCT_BUTTON);
    }
}