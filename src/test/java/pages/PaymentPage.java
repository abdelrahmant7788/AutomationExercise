package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PaymentPage extends BasePage {

    @FindBy(css = "input[data-qa='name-on-card']")
    private WebElement nameOnCardField;

    @FindBy(css = "input[data-qa='card-number']")
    private WebElement cardNumberField;

    @FindBy(css = "input[data-qa='cvc']")
    private WebElement cvcField;

    @FindBy(css = "input[data-qa='expiry-month']")
    private WebElement expiryMonthField;

    @FindBy(css = "input[data-qa='expiry-year']")
    private WebElement expiryYearField;

    @FindBy(css = "button[data-qa='pay-button']")
    private WebElement payAndConfirmButton;

    @FindBy(css = "h2[data-qa='order-placed']")
    private WebElement orderPlacedHeader;

    @FindBy(css = "p.col-sm-9.col-xs-12")
    private WebElement orderSuccessMessage;

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public void enterPaymentDetails(String name, String cardNumber, String cvc,
                                     String expiryMonth, String expiryYear) {
        removeAds();
        type(nameOnCardField, name);
        type(cardNumberField, cardNumber);
        type(cvcField, cvc);
        type(expiryMonthField, expiryMonth);
        type(expiryYearField, expiryYear);
    }

    public void clickPayAndConfirm() {
        removeAds();
        scrollToElement(payAndConfirmButton);
        click(payAndConfirmButton);
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public boolean isOrderPlacedMessageVisible() {
        removeAds();
        try {
            wait.until(ExpectedConditions.visibilityOf(orderPlacedHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getOrderPlacedMessage() {
        return getText(orderPlacedHeader);
    }

    public boolean isPaymentPageActive() {
        return driver.getCurrentUrl().contains("payment") && !driver.getCurrentUrl().contains("payment_done");
    }
}
