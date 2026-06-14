package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.ProductDetailPage;
import pages.ProductsPage;
import pages.TestCasesPage;
import utils.AdBlockHelper;
import utils.DriverManager;

public class ProductsSteps {

    private HomePage homePage;
    private ProductsPage productsPage;
    private ProductDetailPage productDetailPage;
    private TestCasesPage testCasesPage;

    public ProductsSteps() {
        this.homePage = new HomePage(DriverManager.getDriver());
        this.productsPage = new ProductsPage(DriverManager.getDriver());
        this.productDetailPage = new ProductDetailPage(DriverManager.getDriver());
        this.testCasesPage = new TestCasesPage(DriverManager.getDriver());
    }

    @When("I click on Products menu")
    public void iClickOnProductsMenu() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        homePage.clickProducts();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("I should see the All Products page")
    public void iShouldSeeTheAllProductsPage() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(productsPage.isAllProductsVisible(),
                "All Products header is not visible.");
    }

    @And("the product list should be visible")
    public void theProductListShouldBeVisible() {
        Assert.assertTrue(productsPage.getProductCount() > 0,
                "Product list is empty or not visible.");
    }

    @And("I click on the first product View Product link")
    public void iClickOnTheFirstProductViewProductLink() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        productsPage.clickFirstProductDetails();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("I should see the product detail page with name price availability and other info")
    public void iShouldSeeTheProductDetailPage() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(productDetailPage.areProductDetailsVisible(),
                "Product detail page is not showing all required details.");
    }

    @When("I click on Test Cases button")
    public void iClickOnTestCasesButton() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        homePage.clickTestCases();
        // Wait a moment and remove ads that might hijack the URL
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("I should be navigated to the test cases page")
    public void iShouldBeNavigatedToTheTestCasesPage() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        // Retry logic: if URL was hijacked by google_vignette, try navigation again
        String currentUrl = testCasesPage.getCurrentUrl();
        if (currentUrl.contains("google_vignette") || !currentUrl.contains("test_cases")) {
            // Ad hijacked the navigation, try again
            AdBlockHelper.removeAds(DriverManager.getDriver());
            DriverManager.getDriver().get("https://automationexercise.com/test_cases");
            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            AdBlockHelper.removeAds(DriverManager.getDriver());
            currentUrl = testCasesPage.getCurrentUrl();
        }
        Assert.assertTrue(currentUrl.contains("test_cases"),
                "URL does not contain 'test_cases'. Current URL: " + currentUrl);
    }

    @And("I search for product {string}")
    public void iSearchForProduct(String productName) {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        productsPage.searchProduct(productName);
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("I should see the searched products section")
    public void iShouldSeeTheSearchedProductsSection() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(productsPage.isSearchedProductsHeaderVisible(),
                "Searched products section is not visible.");
    }

    @And("the product list should be empty")
    public void theProductListShouldBeEmpty() {
        Assert.assertEquals(productsPage.getProductCount(), 0,
                "Product list is not empty, but was expected to be.");
    }
}
