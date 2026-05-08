package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.SellerPage;

public class VerificationStepDefinitions {

    private SellerPage sellerPage;

    @Then("Saticiya Git butonu goruldugu kontrol edilir")
    public void checkGoToSellerButton() {
        Assert.assertEquals(getSellerPage().getGoToSellerButtonContentDesc(), "Satıcıya Git",
                "Buton content-desc beklenenle eşleşmiyor!");

        Assert.assertTrue(getSellerPage().isGoToSellerButtonClickable(),
                "Satıcıya Git butonu tıklanabilir (clickable) durumda değil!");
    }

    private SellerPage getSellerPage() {
        if (sellerPage == null) {
            sellerPage = new SellerPage();
        }
        return sellerPage;
    }
}