package framework.pages;

import org.openqa.selenium.*;

public class TestCasesPage extends BasePage {
    private final By testCasesHeader = By.xpath("//h2[contains(text(),'Test Cases')]");

    public TestCasesPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return waits.visible(testCasesHeader).isDisplayed();
    }
}
