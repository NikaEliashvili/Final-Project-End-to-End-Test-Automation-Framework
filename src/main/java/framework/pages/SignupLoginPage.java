package framework.pages;

import framework.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class SignupLoginPage extends BasePage {

    // Signup
    private final By signUpText = By.cssSelector(".signup-form h2");
    private final By signupName  = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private final By signupBtn   = By.cssSelector("button[data-qa='signup-button']");

    // Login
    private final By loginTitle = By.cssSelector(".login-form h2");
    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginBtn = By.cssSelector("button[data-qa='login-button']");

    private final By loginError = By.cssSelector(".login-form form p");


    // Account Information page (after clicking Signup)
    private final By accountInfoTitle = By.xpath("//*[contains(text(),'Enter Account Information')]");

    // Title radio buttons
    private final By titleMr  = By.id("id_gender1");
    private final By titleMrs = By.id("id_gender2");

    // Account fields
    private final By password = By.id("password");

    // DOB dropdowns
    private final By days = By.id("days");
    private final By months = By.id("months");
    private final By years = By.id("years");


    // Address info
    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By company = By.id("company");
    private final By address1 = By.id("address1");
    private final By address2 = By.id("address2");
    private final By country = By.id("country");
    private final By state = By.id("state");
    private final By city = By.id("city");
    private final By zipcode = By.id("zipcode");
    private final By mobile = By.id("mobile_number");

    private final By createAccountBtn = By.cssSelector("button[data-qa='create-account']");

    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        openUrl(Config.BASE_URL + "/login");
    }

    public boolean isNewUserSignupVisible() {
        String text = waits.visible(signUpText).getText().trim();
        return text.equals("New User Signup!");
    }

    public SignupLoginPage startSignup(String name, String email) {
        type(signupName, name);
        type(signupEmail, email);
        click(signupBtn);
        return this;
    }

    public AccountCreatedPage completeRegister(String pass) {
        // Wait until account info page is visible
        waits.visible(accountInfoTitle);

        // 1) Title (choose Mr.)
        click(titleMr);

        // 2) Password
        type(password, pass);

        // 3) Date of birth (dropdowns)
        selectByValue(days, "1");
        selectByVisibleText(months, "January");
        selectByValue(years, "1995");


        // 5) Address information
        type(firstName, "Test");
        type(lastName, "User");
        type(company, "Test Company");
        type(address1, "Test Street 1");
        type(address2, "Building 2");

        // 6) Country dropdown
        selectByVisibleText(country, "United States");

        type(state, "TestState");
        type(city, "TestCity");
        type(zipcode, "12345");
        type(mobile, "5551234567");

        // 7) Create account
        click(createAccountBtn);

        return new AccountCreatedPage(driver);
    }




    public boolean isLoginToYourAccountVisible() {
        String text = waits.visible(loginTitle).getText().trim();
        return text.equals("Login to your account");
    }

    public SignupLoginPage enterLoginEmail(String email) {
        type(loginEmail, email);
        return this;
    }

    public SignupLoginPage enterLoginPassword(String password) {
        type(loginPassword, password);
        return this;
    }

    public HomePage clickLogin() {
        click(loginBtn);
        return new HomePage(driver);
    }

    public HomePage login(String email, String password) {
        enterLoginEmail(email);
        enterLoginPassword(password);
        return clickLogin();
    }


    public boolean isLoginErrorVisible() {
        String text = waits.visible(loginError).getText().trim();
        return text.equals("Your email or password is incorrect!");
    }


}
