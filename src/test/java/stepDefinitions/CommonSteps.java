package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;
import utils.AdBlockHelper;
import utils.ConfigReader;
import utils.DriverManager;
import utils.TestContext;

public class CommonSteps {

    private HomePage homePage;
    private LoginPage loginPage;

    public CommonSteps() {
        this.homePage = new HomePage(DriverManager.getDriver());
        this.loginPage = new LoginPage(DriverManager.getDriver());
    }

    @Given("I navigate to the homepage")
    public void iNavigateToTheHomepage() {
        homePage.navigateTo(ConfigReader.getProperty("base.url"));
        // Remove ads after page load
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @When("I click on Signup Login button")
    public void iClickOnSignupLoginButton() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        homePage.clickSignupLogin();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @And("I enter valid email {string} and password {string}")
    public void iEnterValidEmailAndPassword(String email, String password) {
        loginPage.enterLoginEmail(email);
        loginPage.enterLoginPassword(password);
    }

    @And("I click on Login button")
    public void iClickOnLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("I should see Logged in as text with my username")
    public void iShouldSeeLoggedInAsText() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        // Make sure we're on the homepage
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        if (currentUrl.contains("google_vignette")) {
            DriverManager.getDriver().get("https://automationexercise.com");
            try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
            AdBlockHelper.removeAds(DriverManager.getDriver());
        }
        // Re-initialize page to get fresh elements
        homePage = new HomePage(DriverManager.getDriver());
        Assert.assertTrue(homePage.isLoggedIn(),
                "User is not logged in. 'Logged in as' text is not visible.");
    }

    @And("I click on Logout button")
    public void iClickOnLogoutButton() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        homePage.clickLogout();
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("I should be redirected to the Login Signup page")
    public void iShouldBeRedirectedToLoginSignupPage() {
        loginPage = new LoginPage(DriverManager.getDriver());
        Assert.assertTrue(loginPage.isLoginPageVisible(),
                "Login page is not visible after logout.");
    }

    @And("I log in with the registered account")
    public void iLogInWithTheRegisteredAccount() {
        TestContext ctx = TestContext.getInstance();
        loginPage.enterLoginEmail(ctx.getRegisteredEmail());
        loginPage.enterLoginPassword(ctx.getRegisteredPassword());
        loginPage.clickLoginButton();
    }

    @And("I register a new account and log in")
    public void iRegisterANewAccountAndLogIn() {
        // Generate unique credentials
        String name = TestContext.generateUniqueName();
        String email = TestContext.generateUniqueEmail();
        String password = "Abdelrahman@2025";

        // Store in context
        TestContext ctx = TestContext.getInstance();
        ctx.setRegisteredName(name);
        ctx.setRegisteredEmail(email);
        ctx.setRegisteredPassword(password);

        // Signup
        AdBlockHelper.removeAds(DriverManager.getDriver());
        loginPage.enterSignupName(name);
        loginPage.enterSignupEmail(email);
        loginPage.clickSignupButton();

        // Wait for signup form to load
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        AdBlockHelper.removeAds(DriverManager.getDriver());

        // Fill registration form
        pages.RegisterPage registerPage = new pages.RegisterPage(DriverManager.getDriver());
        registerPage.fillAccountDetails(password, "15", "June", "1998");
        registerPage.fillAddressDetails(
                "Abdelrahman", "Tester", "TestCompany",
                "123 Test Street", "United States",
                "California", "Los Angeles", "90001", "01234567890"
        );
        registerPage.clickCreateAccount();
        registerPage.clickContinue();

        // Verify we're on the homepage
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        AdBlockHelper.removeAds(DriverManager.getDriver());

        // If still not on homepage, force navigate
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        if (!currentUrl.equals("https://automationexercise.com/")
                && !currentUrl.equals("https://automationexercise.com")) {
            DriverManager.getDriver().get("https://automationexercise.com");
            try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
            AdBlockHelper.removeAds(DriverManager.getDriver());
        }

        // Re-init home page
        homePage = new HomePage(DriverManager.getDriver());
    }
}
