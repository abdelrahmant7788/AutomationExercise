package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactUsPage extends BasePage {

    @FindBy(css = "div.contact-form h2")
    private WebElement getInTouchHeader;

    @FindBy(css = "input[data-qa='name']")
    private WebElement nameField;

    @FindBy(css = "input[data-qa='email']")
    private WebElement emailField;

    @FindBy(css = "input[data-qa='subject']")
    private WebElement subjectField;

    @FindBy(css = "textarea[data-qa='message']")
    private WebElement messageField;

    @FindBy(css = "input[name='upload_file']")
    private WebElement fileUploadField;

    @FindBy(css = "input[data-qa='submit-button']")
    private WebElement submitButton;

    @FindBy(css = "div.status.alert.alert-success")
    private WebElement successMessage;

    @FindBy(css = "a[href='/']")
    private WebElement homeButton;

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isContactUsPageVisible() {
        return isDisplayed(getInTouchHeader);
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        type(nameField, name);
        type(emailField, email);
        type(subjectField, subject);
        type(messageField, message);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public boolean isSuccessMessageVisible() {
        return isDisplayed(successMessage);
    }

    public String getSuccessMessageText() {
        return getText(successMessage);
    }

    public void clickHomeButton() {
        click(homeButton);
    }
}
