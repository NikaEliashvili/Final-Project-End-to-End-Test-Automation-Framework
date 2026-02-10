package framework.pages;

import framework.config.Config;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

import java.nio.file.Paths;

public class ContactUsPage extends BasePage {

    private final By getInTouchTitle = By.xpath("//h2[contains(normalize-space(),'Get In Touch')]");

    private final By nameInput = By.cssSelector("input[data-qa='name']");
    private final By emailInput = By.cssSelector("input[data-qa='email']");
    private final By subjectInput = By.cssSelector("input[data-qa='subject']");
    private final By messageTextarea = By.cssSelector("textarea[data-qa='message']");

    private final By uploadFileInput = By.name("upload_file");
    private final By submitBtn = By.cssSelector("input[data-qa='submit-button']");

    private final By successMsg = By.cssSelector("div.status.alert.alert-success");
    private final By homeBtn = By.cssSelector("a.btn.btn-success");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isGetInTouchVisible() {
        return waits.visible(getInTouchTitle).isDisplayed();
    }

    public ContactUsPage fillForm(String name, String email, String subject, String message) {
        type(nameInput, name);
        type(emailInput, email);
        type(subjectInput, subject);
        type(messageTextarea, message);
        return this;
    }


    public ContactUsPage uploadFileFromResources(String fileName) {
        String fullPath = Paths.get("src", "test", "resources", "files", fileName)
                .toAbsolutePath()
                .toString();
        waits.visible(uploadFileInput).sendKeys(fullPath);
        return this;
    }

    public ContactUsPage clickSubmit() {
        click(submitBtn);
        return this;
    }

    public ContactUsPage acceptAlertOk() {
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (NoAlertPresentException ignored) {}
        return this;
    }

    public boolean isSuccessMessageVisible() {
        String text = waits.visible(successMsg).getText().trim();
        return text.equals("Success! Your details have been submitted successfully.");
    }

    public HomePage clickHome() {
        click(homeBtn);
        return new HomePage(driver);
    }
}
