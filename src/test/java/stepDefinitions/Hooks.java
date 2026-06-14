package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.AdBlockHelper;
import utils.DriverManager;
import utils.TestContext;

public class Hooks {

    @Before
    public void setUp() {
        DriverManager.initDriver();
        TestContext.reset();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            } catch (Exception e) {
                // Driver might already be closed
            }
        }
        DriverManager.quitDriver();
        TestContext.reset();
    }
}
