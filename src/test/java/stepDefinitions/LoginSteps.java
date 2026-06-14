package stepDefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverManager;

public class LoginSteps {

    private LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage(DriverManager.getDriver());
    }

    @Then("I should see incorrect credentials error message")
    public void iShouldSeeIncorrectCredentialsMessage() {
        Assert.assertTrue(loginPage.isIncorrectCredentialsMessageVisible(),
                "Incorrect credentials error message is not displayed.");
    }
}
