package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {

    @FindBy(css = "#address_delivery")
    private WebElement deliveryAddress;

    @FindBy(css = "#address_invoice")
    private WebElement billingAddress;

    @FindBy(css = "section#cart_items")
    private WebElement cartItemsSection;

    @FindBy(css = "textarea[name='message']")
    private WebElement orderCommentTextarea;

    @FindBy(css = "a.btn.btn-default.check_out")
    private WebElement placeOrderButton;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDeliveryAddressVisible() {
        removeAds();
        // Check if we're on the checkout page
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("google_vignette") || !currentUrl.contains("checkout")) {
            driver.get("https://automationexercise.com/checkout");
            try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
            removeAds();
        }
        try {
            wait.until(ExpectedConditions.visibilityOf(deliveryAddress));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isBillingAddressVisible() {
        removeAds();
        try {
            wait.until(ExpectedConditions.visibilityOf(billingAddress));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getDeliveryAddressText() {
        return getText(deliveryAddress);
    }

    public void enterOrderComment(String comment) {
        removeAds();
        scrollToElement(orderCommentTextarea);
        type(orderCommentTextarea, comment);
    }

    public void clickPlaceOrder() {
        removeAds();
        scrollToElement(placeOrderButton);
        click(placeOrderButton);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        removeAds();
    }
}
