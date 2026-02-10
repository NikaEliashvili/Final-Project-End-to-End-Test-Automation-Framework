package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private final By productName = By.cssSelector(".product-information h2");
    private final By detailsBlock = By.cssSelector(".product-information");
    private final By quantityInput = By.id("quantity");
    private final By addToCartBtn = By.cssSelector(".product-information button.cart"); // "Add to cart" on details page

    private final By viewCartBtn =  By.cssSelector("#cartModal a[href='/view_cart']");


    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        waits.urlContains("/product_details/");
        return waits.visible(detailsBlock).isDisplayed();
    }

    public boolean isProductNameVisible() {
        return waits.visible(productName).isDisplayed();
    }

    public boolean hasCategory() {
        String text = waits.visible(detailsBlock).getText();
        return text.contains("Category:");
    }

    public boolean hasPrice() {
        String text = waits.visible(detailsBlock).getText();
        return text.contains("Rs.");
    }

    public boolean hasAvailability() {
        String text = waits.visible(detailsBlock).getText();
        return text.contains("Availability:");
    }

    public boolean hasCondition() {
        String text = waits.visible(detailsBlock).getText();
        return text.contains("Condition:");
    }

    public boolean hasBrand() {
        String text = waits.visible(detailsBlock).getText();
        return text.contains("Brand:");
    }

    public ProductDetailsPage setQuantity(int qty) {
        waits.visible(quantityInput).clear();
        waits.visible(quantityInput).sendKeys(String.valueOf(qty));
        return this;
    }

    public ProductDetailsPage clickAddToCart() {
        click(addToCartBtn);
        return this;
    }

    public CartPage clickViewCartFromModal() {
        waits.clickable(viewCartBtn).click();
        return new CartPage(driver);
    }
}
