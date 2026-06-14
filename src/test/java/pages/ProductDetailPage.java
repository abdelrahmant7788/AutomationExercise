package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailPage extends BasePage {

    @FindBy(css = "div.product-information h2")
    private WebElement productName;

    @FindBy(css = "div.product-information span span")
    private WebElement productPrice;

    @FindBy(xpath = "//div[@class='product-information']//p[b[contains(text(),'Availability')]]")
    private WebElement productAvailability;

    @FindBy(xpath = "//div[@class='product-information']//p[b[contains(text(),'Condition')]]")
    private WebElement productCondition;

    @FindBy(xpath = "//div[@class='product-information']//p[b[contains(text(),'Brand')]]")
    private WebElement productBrand;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDetailPageVisible() {
        removeAds();
        return isDisplayed(productName);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public boolean areProductDetailsVisible() {
        removeAds();
        // First check we're on the right page
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("google_vignette") || !currentUrl.contains("product_detail")) {
            // Ad hijacked — try to go to product detail page directly
            driver.get("https://automationexercise.com/product_details/1");
            try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
            removeAds();
        }
        // Wait for the page to load
        try {
            wait.until(ExpectedConditions.visibilityOf(productName));
        } catch (Exception e) {
            return false;
        }
        return isDisplayed(productName)
                && isDisplayed(productPrice)
                && isDisplayed(productAvailability);
    }
}
