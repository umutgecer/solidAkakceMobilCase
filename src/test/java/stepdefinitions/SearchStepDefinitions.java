package stepdefinitions;

import base.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;

public class SearchStepDefinitions {

    private HomePage homePage;

    @Given("Akakçe uygulamasi baslatilir")
    public void startApplication() {
        Assert.assertTrue(DriverManager.isDriverInitialized(), "Akakçe uygulaması başlatılamadı.");
    }

    @When("Arama inputuna Laptop yazilir ve aratilir")
    public void searchBox() {
        getHomePage().tapSearchBox();
        getHomePage().typeSearchQuery("Laptop");
    }

    private HomePage getHomePage() {
        if (homePage == null) {
            homePage = new HomePage();
        }
        return homePage;
    }
}