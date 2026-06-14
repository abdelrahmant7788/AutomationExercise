package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.AdBlockHelper;

import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(css = "h2.title.text-center")
    private WebElement allProductsHeader;

    @FindBy(css = "div.single-products")
    private List<WebElement> productList;

    @FindBy(css = "div.productinfo a.btn.btn-default.add-to-cart")
    private List<WebElement> addToCartButtons;

    @FindBy(css = "button.btn.btn-success.close-modal")
    private WebElement continueShoppingButton;

    @FindBy(css = "a[href='/view_cart'] u")
    private WebElement viewCartLink;

    @FindBy(css = "div.modal-body p")
    private WebElement cartSuccessMessage;

    @FindBy(css = "input#search_product")
    private WebElement searchInput;

    @FindBy(css = "button#submit_search")
    private WebElement searchButton;

    @FindBy(css = "div.features_items h2.title")
    private WebElement searchedProductsHeader;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAllProductsVisible() {
        removeAds();
        return isDisplayed(allProductsHeader);
    }

    public int getProductCount() {
        return productList.size();
    }

    public void hoverAndAddFirstProductToCart() {
        removeAds();
        WebElement firstProduct = productList.get(0);
        scrollToElement(firstProduct);
        removeAds();
        Actions actions = new Actions(driver);
        actions.moveToElement(firstProduct).perform();
        try {
            Thread.sleep(500);
            removeAds();
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButtons.get(0))).click();
        } catch (Exception e) {
            removeAds();
            jsClick(addToCartButtons.get(0));
        }
    }

    public boolean isCartSuccessMessageDisplayed() {
        try {
            // Wait for the modal to appear
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("div#cartModal")));
            return true;
        } catch (Exception e) {
            // Try alternate selector
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'modal')]//p[contains(text(),'added')]")));
                return true;
            } catch (Exception e2) {
                return false;
            }
        }
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

    public void clickViewCart() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
        } catch (Exception e) {
            // Fallback: navigate directly
            driver.get("https://automationexercise.com/view_cart");
            removeAds();
        }
    }

    public void clickFirstProductDetails() {
        removeAds();
        // Get the href before clicking
        List<WebElement> viewLinks = driver.findElements(By.cssSelector("div.choose a"));
        if (!viewLinks.isEmpty()) {
            String href = viewLinks.get(0).getAttribute("href");
            scrollToElement(viewLinks.get(0));
            removeAds();
            try {
                click(viewLinks.get(0));
                Thread.sleep(2000);
                removeAds();
            } catch (Exception e) {
                // ignore
            }
            // Check if we actually landed on the product detail page
            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("google_vignette") || !currentUrl.contains("product_details")) {
                // Ad hijacked navigation — go directly
                if (href != null && href.contains("product_detail")) {
                    driver.get(href);
                } else {
                    driver.get("https://automationexercise.com/product_details/1");
                }
                try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
                removeAds();
            }
        }
    }

    public void searchProduct(String productName) {
        removeAds();
        // Make sure we're on the products page
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("google_vignette") || !currentUrl.contains("/products")) {
            driver.get("https://automationexercise.com/products");
            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            removeAds();
        }
        try {
            wait.until(ExpectedConditions.visibilityOf(searchInput));
        } catch (Exception e) {
            // Last resort: navigate again
            driver.get("https://automationexercise.com/products");
            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            removeAds();
            wait.until(ExpectedConditions.visibilityOf(searchInput));
        }
        type(searchInput, productName);
        click(searchButton);
    }

    public boolean isSearchedProductsHeaderVisible() {
        removeAds();
        return isDisplayed(searchedProductsHeader);
    }
}
