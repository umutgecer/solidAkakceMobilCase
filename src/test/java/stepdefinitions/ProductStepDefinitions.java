package stepdefinitions;

import io.cucumber.java.en.When;
import pages.ProductDetailPage;
import pages.SearchResultPage;

public class ProductStepDefinitions {

    private SearchResultPage searchResultPage;
    private ProductDetailPage productDetailPage;

    @When("Urun listesinde 10. urun seçilir")
    public void clickProduct() {
        getSearchResultPage().tapProductAtIndex(10);
    }

    @When("Detay sayfasindaki Urune Git butonuna basilir")
    public void clickGoToProductButton() {
        getProductDetailPage().tapGoToProduct();
    }

    private SearchResultPage getSearchResultPage() {
        if (searchResultPage == null) {
            searchResultPage = new SearchResultPage();
        }
        return searchResultPage;
    }

    private ProductDetailPage getProductDetailPage() {
        if (productDetailPage == null) {
            productDetailPage = new ProductDetailPage();
        }
        return productDetailPage;
    }
}