package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;
import pages.RegisterPage;
import utils.AdBlockHelper;
import utils.DriverManager;
import utils.TestContext;

public class RegistrationSteps {

    private LoginPage loginPage;
    private RegisterPage registerPage;

    public RegistrationSteps() {
        this.loginPage = new LoginPage(DriverManager.getDriver());
        this.registerPage = new RegisterPage(DriverManager.getDriver());
    }

    @And("I enter a unique name and email in the Signup section")
    public void iEnterAUniqueNameAndEmailInTheSignupSection() {
        String name = TestContext.generateUniqueName();
        String email = TestContext.generateUniqueEmail();

        // Store in context for later use
        TestContext ctx = TestContext.getInstance();
        ctx.setRegisteredName(name);
        ctx.setRegisteredEmail(email);
        ctx.setRegisteredPassword("Abdelrahman@2025");

        loginPage.enterSignupName(name);
        loginPage.enterSignupEmail(email);
    }

    @And("I enter a name {string} and email {string} in the Signup section")
    public void iEnterANameAndEmailInTheSignupSection(String name, String email) {
        loginPage.enterSignupName(name);
        loginPage.enterSignupEmail(email);
    }

    @And("I click on Signup button")
    public void iClickOnSignupButton() {
        loginPage.clickSignupButton();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @And("I fill all required fields with valid details")
    public void iFillAllRequiredFieldsWithValidDetails() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        registerPage.fillAccountDetails("Abdelrahman@2025", "15", "June", "1998");
        registerPage.fillAddressDetails(
                "Abdelrahman", "Tester", "TestCompany",
                "123 Test Street", "United States",
                "California", "Los Angeles", "90001", "01234567890"
        );
    }

    @And("I click on Create Account button")
    public void iClickOnCreateAccountButton() {
        registerPage.clickCreateAccount();
    }

    @Then("I should see the account created message {string}")
    public void iShouldSeeTheAccountCreatedMessage(String expectedMessage) {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        String actualMessage = registerPage.getAccountCreatedMessage();
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Expected message '" + expectedMessage + "' but got: '" + actualMessage + "'");
    }

    @And("I click Continue button after account creation")
    public void iClickContinueButtonAfterAccountCreation() {
        registerPage.clickContinue();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("I should see the email already exists error message")
    public void iShouldSeeTheEmailAlreadyExistsErrorMessage() {
        Assert.assertTrue(loginPage.isEmailExistsMessageVisible(),
                "Email already exists error message is not visible.");
    }

    @And("I enter the same registered email in the Signup section")
    public void iEnterTheSameRegisteredEmailInTheSignupSection() {
        TestContext ctx = TestContext.getInstance();
        loginPage.enterSignupName("DuplicateUser");
        loginPage.enterSignupEmail(ctx.getRegisteredEmail());
    }
}
