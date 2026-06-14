package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = "tbody tr")
    private List<WebElement> cartItems;

    @FindBy(css = "a.btn.btn-default.check_out")
    private WebElement proceedToCheckoutButton;

    @FindBy(css = "section#cart_items")
    private WebElement cartSection;

    @FindBy(css = "b")
    private List<WebElement> cartItemNames;

    @FindBy(xpath = "//div[contains(@class,'modal')]//a[@href='/login']")
    private WebElement registerLoginModalLink;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean isCartPageVisible() {
        removeAds();
        try {
            wait.until(ExpectedConditions.visibilityOf(cartSection));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCartNotEmpty() {
        removeAds();
        return !cartItems.isEmpty();
    }

    public void clickProceedToCheckout() {
        removeAds();
        scrollToElement(proceedToCheckoutButton);
        click(proceedToCheckoutButton);
        // Wait for checkout page to load
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        removeAds();
        // Verify we're on checkout page — if ad hijacked, navigate directly
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("google_vignette") || !currentUrl.contains("checkout")) {
            driver.get("https://automationexercise.com/checkout");
            try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
            removeAds();
        }
    }

    public void clickProceedToCheckoutOnly() {
        removeAds();
        scrollToElement(proceedToCheckoutButton);
        click(proceedToCheckoutButton);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public boolean isCheckoutModalVisible() {
        removeAds();
        try {
            wait.until(ExpectedConditions.visibilityOf(registerLoginModalLink));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
