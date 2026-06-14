package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.AdBlockHelper;
import utils.WaitHelper;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WaitHelper waitHelper;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Removes ads before performing any action.
     */
    protected void removeAds() {
        AdBlockHelper.removeAds(driver);
    }

    /**
     * Click with ad removal and JS fallback.
     * First tries normal Selenium click. If intercepted by an ad overlay,
     * removes ads and retries with JavaScript click.
     */
    protected void click(WebElement element) {
        removeAds();
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (ElementClickInterceptedException e) {
            // Ads might still be blocking - remove again and use JS click
            removeAds();
            scrollToElement(element);
            jsClick(element);
        } catch (TimeoutException e) {
            // Element might not be clickable yet due to overlay
            removeAds();
            scrollToElement(element);
            jsClick(element);
        }
    }

    protected void type(WebElement element, String text) {
        removeAds();
        wait.until(ExpectedConditions.visibilityOf(element)).clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        removeAds();
        return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Scrolls the page so that the element is centered in the viewport.
     */
    protected void scrollToElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);
            Thread.sleep(300);
        } catch (Exception e) {
            // Ignore scroll errors
        }
    }

    /**
     * Clicks an element using JavaScript — bypasses any overlays.
     */
    protected void jsClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    /**
     * Checks if the current URL has been hijacked by a Google ad vignette
     * and navigates back if so.
     */
    protected void handleAdHijack() {
        try {
            String url = driver.getCurrentUrl();
            if (url.contains("google_vignette")) {
                driver.navigate().back();
                Thread.sleep(1000);
                removeAds();
            }
        } catch (Exception e) {
            // Ignore
        }
    }
}
