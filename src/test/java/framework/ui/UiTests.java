package framework.ui;

import framework.driver.DriverManager;
import framework.pages.*;
import framework.utils.RandomDataUtil;
import framework.utils.TestData;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

@Epic("AutomationExercise")
@Feature("UI Tests")
public class UiTests extends UiBaseTest {


    @Test(description = "TC1 Register User")
    @Story("Test Case 1: Register User")
    public void tc01_registerUser() {
        final String email = RandomDataUtil.randomEmail();
        final String password = RandomDataUtil.password();
        final String name = RandomDataUtil.randomName();

        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible());

        SignupLoginPage login = new SignupLoginPage(DriverManager.getDriver());
        login.open();
        Assert.assertTrue(login.isNewUserSignupVisible(), "Signup text is not correct or not visible");

        // 14. Verify that 'Account Created!' is visible
        AccountCreatedPage created = login.startSignup(name, email)
                .completeRegister(password);
        Assert.assertTrue(created.isAccountCreatedVisible(), "Account Created page not visible!");

        // 15. Click 'Continue' button
        HomePage homeAfterCreate = created.clickContinue();

        // 16. Verify that 'Logged in as username' is visible
        Assert.assertTrue(homeAfterCreate.isLoggedInAsVisible(name),
                "Logged in as username is not visible!");

        // 17. Click 'Delete Account' button
        AccountDeletedPage deleted = homeAfterCreate.clickDeleteAccount();

        // 18. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
        Assert.assertTrue(deleted.isAccountDeletedVisible(), "Account Deleted page not visible!");
        deleted.clickContinue();
    }


    @Test(description = "TC2 Login User with correct email and password")
    @Story("Test Case 2: Login User with correct email and password")
    public void tc02_loginUserCorrect() {
        final String email = TestData.email();
        final String password = TestData.password();
        final String name = TestData.name();

        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");


        SignupLoginPage loginPage = home.clickSignupLogin();

        Assert.assertTrue(loginPage.isLoginToYourAccountVisible());

        HomePage homeAfterLogin = loginPage.login(email, password);

        // Verify logged in as username
        Assert.assertTrue(homeAfterLogin.isLoggedInAsVisible(name), "Logged in as username not visible!");


        // DELETE ACCOUNT WORKS! BUT IS DISABLED TO MAINTAIN VALID EMAIL AND PASSWORD

        // Click delete account
        // AccountDeletedPage deleted = homeAfterLogin.clickDeleteAccount();

        // Verify deleted
        // Assert.assertTrue(deleted.isAccountDeletedVisible(), "ACCOUNT DELETED not visible!");
    }


    @Test(description = "TC3 Login User with incorrect email and password")
    @Story("Test Case 3: Login User with incorrect email and password")
    public void tc03_loginUserIncorrect() {

        // 1-3 Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // 4 Click Signup/Login
        SignupLoginPage loginPage = home.clickSignupLogin();

        // 5 Verify 'Login to your account'
        Assert.assertTrue(loginPage.isLoginToYourAccountVisible(),
                "'Login to your account' is not visible!");

        // 6 Enter incorrect email + password
        String wrongEmail = "wrong" + System.currentTimeMillis() + "@mailinator.com";
        String wrongPassword = "WrongPass123";

        // 7 Click login
        loginPage.login(wrongEmail, wrongPassword);

        // 8 Verify error message
        Assert.assertTrue(loginPage.isLoginErrorVisible(),
                "Error message is not visible or not correct!");
    }


    @Test(description = "TC4 Logout User")
    @Story("Test Case 4: Logout User")
    public void tc04_logoutUser() {

        final String email = TestData.email();
        final String password = TestData.password();
        final String name = TestData.name();

        // 1-3 Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // 4 Click Signup/Login
        SignupLoginPage loginPage = home.clickSignupLogin();

        HomePage homeAfterLogin = loginPage.login(email, password);

        // Verify logged in as username
        Assert.assertTrue(homeAfterLogin.isLoggedInAsVisible(name), "Logged in as username not visible!");

        // Click Logout
        SignupLoginPage loginAfterLogout = homeAfterLogin.clickLogout();

        // Verify navigated to login page
        Assert.assertTrue(loginAfterLogout.isLoginToYourAccountVisible(),
                "User is not navigated to login page after logout!");
    }


    @Test(description = "TC5 Contact Us Form")
    @Story("Test Case 5: Contact Us Form")
    public void tc05_contactUsForm() {

        // Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // Click Contact Us
        ContactUsPage contact = home.clickContactUs();

        // Verify GET IN TOUCH
        Assert.assertTrue(contact.isGetInTouchVisible(), "'GET IN TOUCH' is not visible!");

        // Fill form
        contact.fillForm(
                "Test User",
                "test" + System.currentTimeMillis() + "@mailinator.com",
                "Test Subject",
                "Hello! This is a test message."
        );

        // Upload file
        contact.uploadFileFromResources("contact_us_photo.jpg");

        // Submit
        contact.clickSubmit();

        // 9 Click OK on alert
        contact.acceptAlertOk();

        // 10 Verify success message
        Assert.assertTrue(contact.isSuccessMessageVisible(),
                "Success message is not visible or not correct!");

        // 11 Click Home and verify landed on home page
        HomePage backHome = contact.clickHome();
        Assert.assertTrue(backHome.isHomeVisible(), "Did not land on home page after clicking Home!");
    }

    @Test(description = "TC6 Verify All Products and product detail page")
    @Story("Test Case 6: Verify All Products and product detail page")
    public void tc06_verifyAllProductsAndDetails() {

        // Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // Click Products
        ProductsPage products = home.clickProducts();

        // Verify navigated to ALL PRODUCTS page
        Assert.assertTrue(products.isAllProductsPageOpened(), "ALL PRODUCTS page not opened!");

        // Products list visible
        Assert.assertTrue(products.isProductsListVisible(), "Products list is not visible!");

        // Click View Product of first product
        ProductDetailsPage details = products.openFirstProduct();

        // Verify landed to product detail page
        Assert.assertTrue(details.isOpened(), "Product details page not opened!");

        // Verify required details
        Assert.assertTrue(details.isProductNameVisible(), "Product name is not visible!");
        Assert.assertTrue(details.hasCategory(), "Category is not visible!");
        Assert.assertTrue(details.hasPrice(), "Price is not visible!");
        Assert.assertTrue(details.hasAvailability(), "Availability is not visible!");
        Assert.assertTrue(details.hasCondition(), "Condition is not visible!");
        Assert.assertTrue(details.hasBrand(), "Brand is not visible!");
    }

    @Test(description = "TC7 Search Product")
    @Story("Test Case 7: Search Product")
    public void tc07_searchProduct() {

        String keyword = "men"; // simple keyword that usually returns results

        // Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // Click Products
        ProductsPage products = home.clickProducts();

        // Verify ALL PRODUCTS page
        Assert.assertTrue(products.isAllProductsPageOpened(), "ALL PRODUCTS page not opened!");

        // Search product
        products.searchFor(keyword);

        // Verify 'SEARCHED PRODUCTS' visible
        Assert.assertTrue(products.isSearchedProductsVisible(), "'SEARCHED PRODUCTS' title not visible!");

        // Verify related products are visible
        Assert.assertTrue(products.hasSearchResults(), "No products were shown after search!");
        Assert.assertTrue(products.areAllResultsRelatedTo(keyword),
                "Not all searched results are related to the keyword: " + keyword);
    }

    @
    Test(description = "TC8 Add Products in Cart")
    @Story("Test Case 8: Add Products in Cart")
    public void tc08_addProductsInCart() {

        // Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // Click Products
        ProductsPage products = home.clickProducts();
        Assert.assertTrue(products.isAllProductsPageOpened(), "ALL PRODUCTS page not opened!");

        // Hover first product and click Add to cart
        products.addProductToCartByIndex(0).clickContinueShopping();

        // Hover second product and click Add to cart
        CartPage cart = products.addProductToCartByIndex(1).clickViewCart();

        // View cart
        Assert.assertTrue(cart.isOpened(), "Cart page not opened!");

        // Verify both products are added
        Assert.assertEquals(cart.getCartItemCount(), 2, "Cart does not contain 2 products!");

        // Verify prices, quantity and total price visible
        Assert.assertTrue(cart.hasPricesQuantitiesTotalsForAllItems(),
                "Prices/Quantities/Totals are not visible for all cart items!");
        Assert.assertTrue(cart.allTotalsLookValid(),
                "Totals are not valid (expected Rs. format).");
    }

    @Test(description = "TC9 Verify Product quantity in Cart")
    @Story("Test Case 9: Verify Product quantity in Cart")
    public void tc09_verifyProductQuantityInCart() {

        // Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // Click 'View Product' for any product on home page
        ProductDetailsPage details = home.clickFirstViewProduct();

        // Verify product detail is opened
        Assert.assertTrue(details.isOpened(), "Product details page not opened!");

        // Increase quantity to 4 & add to cart & Click 'View Cart' button
        CartPage cart = details.setQuantity(4).clickAddToCart().clickViewCartFromModal();

        Assert.assertTrue(cart.isOpened(), "Cart page not opened!");

        // Verify product is displayed with exact quantity
        Assert.assertTrue(cart.hasQuantity(4), "Quantity in cart is not 4!");
    }


    @Test(description = "TC10 Remove Products From Cart")
    @Story("Test Case 10: Remove Products From Cart")
    public void tc10_removeProductsFromCart() {

        // Launch + open home + verify
        HomePage home = new HomePage(DriverManager.getDriver());
        home.open();
        Assert.assertTrue(home.isHomeVisible(), "Home page is not visible!");

        // Add products to cart (we add 1 product, enough to test remove)
        ProductsPage products = home.clickProducts();
        Assert.assertTrue(products.isAllProductsPageOpened(), "ALL PRODUCTS page not opened!");

        products.addProductToCartByIndex(0).clickContinueShopping()
                .addProductToCartByIndex(1).clickContinueShopping();

        // Click Cart button in navbar
        CartPage cart = home.clickCart();
        Assert.assertTrue(cart.isOpened(), "Cart page not opened!");

        // Verify cart page displayed
        int items = cart.getCartItemCount();
        Assert.assertTrue(items > 0, "Cart is empty before removal!");

        // Click X for a product
        cart.removeFirstItem();

        Assert.assertTrue(cart.waitUntilItemCountDecreases(items),
                "Product was not removed from cart!");
    }


}
