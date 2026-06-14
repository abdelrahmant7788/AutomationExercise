package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.ContactUsPage;
import utils.AdBlockHelper;
import utils.DriverManager;

import java.time.Duration;

public class ContactUsSteps {

    private ContactUsPage contactUsPage;

    public ContactUsSteps() {
        this.contactUsPage = new ContactUsPage(DriverManager.getDriver());
    }

    @When("I click on Contact Us menu")
    public void iClickOnContactUsMenu() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        new pages.HomePage(DriverManager.getDriver()).clickContactUs();
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(contactUsPage.isContactUsPageVisible(),
                "Contact Us page is not visible.");
    }

    @And("I fill the contact form with name {string} email {string} subject {string} and message {string}")
    public void iFillTheContactForm(String name, String email, String subject, String message) {
        contactUsPage.fillContactForm(name, email, subject, message);
    }

    @And("I click Submit button and accept the alert")
    public void iClickSubmitButtonAndAcceptTheAlert() {
        contactUsPage.clickSubmit();
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (Exception e) {
            // No alert present, proceed normally
        }
    }

    @Then("I should see contact us success message")
    public void iShouldSeeSuccessMessage() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(contactUsPage.isSuccessMessageVisible(),
                "Contact Us success message is not visible.");
    }

    @And("I click Submit button without filling the form")
    public void iClickSubmitButtonWithoutFillingTheForm() {
        contactUsPage.clickSubmit();
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.dismiss();
        } catch (Exception e) {
            // No alert, form validation handled by browser
        }
    }

    @Then("the form should not be submitted")
    public void theFormShouldNotBeSubmitted() {
        Assert.assertFalse(contactUsPage.isSuccessMessageVisible(),
                "Success message should not be visible for empty form submission.");
    }
}
