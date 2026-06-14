package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // --- Login Section ---
    @FindBy(css = "div[class='login-form'] h2")
    private WebElement loginHeader;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement loginEmailField;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement loginPasswordField;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[contains(text(),'Your email or password is incorrect')]")
    private WebElement incorrectCredentialsMessage;

    // --- Signup Section ---
    @FindBy(css = "div[class='signup-form'] h2")
    private WebElement signupHeader;

    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement signupNameField;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement signupEmailField;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(xpath = "//p[contains(text(),'Email Address already exist')]")
    private WebElement emailExistsMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterLoginEmail(String email) {
        type(loginEmailField, email);
    }

    public void enterLoginPassword(String password) {
        type(loginPasswordField, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void login(String email, String password) {
        enterLoginEmail(email);
        enterLoginPassword(password);
        clickLoginButton();
    }

    public void enterSignupName(String name) {
        type(signupNameField, name);
    }

    public void enterSignupEmail(String email) {
        type(signupEmailField, email);
    }

    public void clickSignupButton() {
        click(signupButton);
    }

    public void signup(String name, String email) {
        enterSignupName(name);
        enterSignupEmail(email);
        clickSignupButton();
    }

    public boolean isIncorrectCredentialsMessageVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(incorrectCredentialsMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmailExistsMessageVisible() {
        return isDisplayed(emailExistsMessage);
    }

    public boolean isLoginPageVisible() {
        return isDisplayed(loginHeader);
    }
}
