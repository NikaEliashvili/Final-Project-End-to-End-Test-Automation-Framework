package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountDeletedPage extends BasePage {

    private final By accountDeletedText = By.cssSelector("h2[data-qa='account-deleted']");
    private final By continueBtn = By.cssSelector("a[data-qa='continue-button']");

    public AccountDeletedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountDeletedVisible() {
        String text = waits.visible(accountDeletedText).getText().trim();
        return text.equalsIgnoreCase("Account Deleted!");
    }

    public HomePage clickContinue() {
        click(continueBtn);
        return new HomePage(driver);
    }
}
