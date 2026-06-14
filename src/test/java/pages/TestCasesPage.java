package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TestCasesPage extends BasePage {

    @FindBy(css = "div.col-sm-12 h2.title")
    private WebElement testCasesHeader;

    @FindBy(css = "div.panel-group")
    private WebElement testCasesPanelGroup;

    public TestCasesPage(WebDriver driver) {
        super(driver);
    }

    public boolean isTestCasesPageVisible() {
        return isDisplayed(testCasesHeader) || isDisplayed(testCasesPanelGroup);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
