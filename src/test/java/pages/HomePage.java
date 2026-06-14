package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginButton;

    @FindBy(css = "a[href='/products']")
    private WebElement productsButton;

    @FindBy(css = "a[href='/contact_us']")
    private WebElement contactUsButton;

    @FindBy(css = "a[href='/test_cases']")
    private WebElement testCasesButton;

    @FindBy(css = "a[href='/view_cart']")
    private WebElement cartButton;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutButton;

    @FindBy(xpath = "//a[contains(text(),'Logged in as')]")
    private WebElement loggedInAsText;

    @FindBy(css = "div#slider-carousel")
    private WebElement homePageSlider;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public void clickSignupLogin() {
        removeAds();
        click(signupLoginButton);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public void clickProducts() {
        removeAds();
        click(productsButton);
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        removeAds();
        // Check if ad hijacked
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("google_vignette") || !currentUrl.contains("products")) {
            driver.get("https://automationexercise.com/products");
            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            removeAds();
        }
    }

    public void clickContactUs() {
        removeAds();
        click(contactUsButton);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public void clickTestCases() {
        removeAds();
        click(testCasesButton);
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public void clickCart() {
        removeAds();
        click(cartButton);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public void clickLogout() {
        removeAds();
        click(logoutButton);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public boolean isLoggedIn() {
        removeAds();
        try {
            wait.until(ExpectedConditions.visibilityOf(loggedInAsText));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoggedInUsername() {
        return getText(loggedInAsText).replace("Logged in as ", "").trim();
    }

    public boolean isHomePageVisible() {
        return isDisplayed(homePageSlider);
    }
}
