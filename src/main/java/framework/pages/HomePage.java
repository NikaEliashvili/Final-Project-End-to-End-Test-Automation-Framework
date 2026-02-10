package framework.pages;

import framework.config.Config;
import org.openqa.selenium.*;

public class HomePage extends BasePage {

    private final By signupLoginBtn = By.cssSelector("a[href='/login']");
    private final By cartBtn   = By.cssSelector("a[href='/view_cart']");
    private final By productsBtn    = By.cssSelector("a[href='/products']");
    private final By contactUsBtn   = By.cssSelector("a[href='/contact_us']");
    private final By logoutBtn = By.cssSelector("a[href='/logout']");
    private final By loggedInAs = By.cssSelector("a:has(i.fa-user)");
    private final By deleteAccountBtn = By.cssSelector("a[href='/delete_account']");

    // Subscription (footer)
    private final By subscriptionTitle = By.xpath("//*[contains(text(),'Subscription') or contains(text(),'SUBSCRIPTION')]");
    private final By subscriptionEmail = By.id("susbscribe_email");
    private final By subscriptionArrow = By.id("subscribe");
    private final By subscriptionSuccess = By.xpath("//*[contains(text(),'You have been successfully subscribed!')]");

    private final By firstViewProductOnHome = By.cssSelector("a[href^='/product_details/']");


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(Config.BASE_URL);
        return this;
    }

    public SignupLoginPage clickSignupLogin() {
        click(signupLoginBtn);
        return new SignupLoginPage(driver);
    }

    public SignupLoginPage clickLogout() {
        click(logoutBtn);
        return new SignupLoginPage(driver);
    }

    public ProductsPage clickProducts() {
        click(productsBtn);
        return new ProductsPage(driver);
    }

    public CartPage clickCart() {
        click(cartBtn);
        return new CartPage(driver);
    }

    public ProductDetailsPage clickFirstViewProduct() {
        click(firstViewProductOnHome);
        return new ProductDetailsPage(driver);
    }

    public ContactUsPage clickContactUs() {
        click(contactUsBtn);
        return new ContactUsPage(driver);
    }

    public void subscribe(String email) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        waits.visible(subscriptionTitle);
        waits.visible(subscriptionEmail).sendKeys(email);
        click(subscriptionArrow);
        waits.visible(subscriptionSuccess);
    }

    public boolean isLoggedInAsVisible(String expectedName) {
        String text = waits.visible(loggedInAs).getText().trim();
        // text usually looks like: "Logged in as <name>"
        return text.equalsIgnoreCase("Logged in as " + expectedName);
    }

    public AccountDeletedPage clickDeleteAccount() {
        click(deleteAccountBtn);
        return new AccountDeletedPage(driver);
    }


    public boolean isHomeVisible() {
        String url = driver.getCurrentUrl();
        if(url != null){
            return driver.getCurrentUrl().startsWith(Config.BASE_URL);
        }
        return false;
    }
}
