package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage extends BasePage {

    @FindBy(css = "input[id='id_gender1']")
    private WebElement mrRadioButton;

    @FindBy(css = "input[data-qa='password']")
    private WebElement passwordField;

    @FindBy(css = "select[data-qa='days']")
    private WebElement dayDropdown;

    @FindBy(css = "select[data-qa='months']")
    private WebElement monthDropdown;

    @FindBy(css = "select[data-qa='years']")
    private WebElement yearDropdown;

    @FindBy(css = "input[data-qa='first_name']")
    private WebElement firstNameField;

    @FindBy(css = "input[data-qa='last_name']")
    private WebElement lastNameField;

    @FindBy(css = "input[data-qa='company']")
    private WebElement companyField;

    @FindBy(css = "input[data-qa='address']")
    private WebElement addressField;

    @FindBy(css = "select[data-qa='country']")
    private WebElement countryDropdown;

    @FindBy(css = "input[data-qa='state']")
    private WebElement stateField;

    @FindBy(css = "input[data-qa='city']")
    private WebElement cityField;

    @FindBy(css = "input[data-qa='zipcode']")
    private WebElement zipcodeField;

    @FindBy(css = "input[data-qa='mobile_number']")
    private WebElement mobileNumberField;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(css = "h2[data-qa='account-created']")
    private WebElement accountCreatedHeader;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElement continueButton;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void fillAccountDetails(String password, String day, String month, String year) {
        removeAds();
        click(mrRadioButton);
        type(passwordField, password);
        new Select(dayDropdown).selectByValue(day);
        new Select(monthDropdown).selectByVisibleText(month);
        new Select(yearDropdown).selectByValue(year);
    }

    public void fillAddressDetails(String firstName, String lastName, String company,
                                    String address, String country, String state,
                                    String city, String zipcode, String mobile) {
        removeAds();
        scrollToElement(firstNameField);
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(companyField, company);
        type(addressField, address);
        new Select(countryDropdown).selectByVisibleText(country);
        type(stateField, state);
        type(cityField, city);
        type(zipcodeField, zipcode);
        type(mobileNumberField, mobile);
    }

    public void clickCreateAccount() {
        removeAds();
        scrollToElement(createAccountButton);
        click(createAccountButton);
        // Wait for account created page to load
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        removeAds();
    }

    public void clickContinue() {
        removeAds();
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            jsClick(continueButton);  // Use JS click to avoid ad interception
        } catch (Exception e) {
            // If button not found, navigate to home directly
            driver.get("https://automationexercise.com");
        }
        // Wait for page to load
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        removeAds();
        // Check if ad hijacked the navigation
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("google_vignette") || currentUrl.contains("ad_click")) {
            driver.get("https://automationexercise.com");
            try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
            removeAds();
        }
    }

    public boolean isAccountCreatedMessageVisible() {
        removeAds();
        return isDisplayed(accountCreatedHeader);
    }

    public String getAccountCreatedMessage() {
        removeAds();
        try {
            wait.until(ExpectedConditions.visibilityOf(accountCreatedHeader));
        } catch (Exception e) {
            // ignore
        }
        return getText(accountCreatedHeader);
    }
}
