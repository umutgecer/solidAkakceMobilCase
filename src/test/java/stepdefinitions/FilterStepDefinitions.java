package stepdefinitions;

import io.cucumber.java.en.When;
import pages.FilterPage;
import pages.SearchResultPage;

public class FilterStepDefinitions {

    private SearchResultPage searchResultPage;
    private FilterPage filterPage;

    @When("Sayfa kaydirilir ve filtrele butonuna tiklanir")
    public void clickFilterButton() {
        getSearchResultPage().tapFilterButton();
    }

    @When("Cozunurluk altindan 4K secilir")
    public void select4K() {
        getFilterPage().select4KOption();
    }

    @When("Urunleri Gor butonuna tiklanir")
    public void seeProducts() {
        getFilterPage().tapShowProductsButton();
    }

    @When("Listelenen sonuclar 'En Yuksek Fiyat' seklinde siralanir")
    public void selectHighPrice() {
        getSearchResultPage().tapSortButton();
        getSearchResultPage().selectHighestPriceSort();
    }

    private SearchResultPage getSearchResultPage() {
        if (searchResultPage == null) {
            searchResultPage = new SearchResultPage();
        }
        return searchResultPage;
    }

    private FilterPage getFilterPage() {
        if (filterPage == null) {
            filterPage = new FilterPage();
        }
        return filterPage;
    }
}