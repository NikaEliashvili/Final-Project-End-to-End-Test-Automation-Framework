package framework.pages;

import framework.utils.WaitUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class BasePage {
    protected final WebDriver driver;
    protected final WaitUtil waits;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtil(driver);
    }

    protected void openUrl(String url) {
        driver.get(url);
    }

    protected void click(By locator) {
        waits.clickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement el = waits.visible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected void selectByVisibleText(By locator, String text) {
        Select select = new Select(waits.visible(locator));
        select.selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value) {
        Select select = new Select(waits.visible(locator));
        select.selectByValue(value);
    }
}
