package framework.pages;

import framework.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountCreatedPage extends BasePage {

    private final By accountCreatedText = By.cssSelector("h2[data-qa='account-created']");
    private final By continueBtn = By.cssSelector("a[data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountCreatedVisible() {
        String text = waits.visible(accountCreatedText).getText().trim();
        return text.equalsIgnoreCase("ACCOUNT CREATED!");
    }

    public HomePage clickContinue() {
        click(continueBtn);
        return new HomePage(driver);
    }
}
