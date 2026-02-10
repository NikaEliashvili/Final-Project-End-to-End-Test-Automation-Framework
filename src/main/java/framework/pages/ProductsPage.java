package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ProductsPage extends BasePage {

    // Headings
    private final By allProductsTitle = By.xpath("//h2[contains(normalize-space(),'All Products')]");
    private final By searchedProductsTitle = By.xpath("//h2[contains(normalize-space(),'Searched Products')]");

    // Page blocks
    private final By productsList = By.cssSelector(".features_items");

    // Product cards (generic list)
    private final By productCards = By.cssSelector(".features_items .col-sm-4");

    // Product details link (first match on the page)
    private final By firstViewProduct = By.cssSelector("a[href^='/product_details/']");

    // Search
    private final By searchInput = By.id("search_product");
    private final By searchBtn = By.id("submit_search");
    private final By searchedProductsItems = By.cssSelector(".features_items .product-image-wrapper");
    private final By productNameInCard = By.cssSelector(".productinfo p");

    // Add-to-cart inside a card (relative locators)
    private final By addToCartOverlayBtn = By.cssSelector(".product-overlay a.add-to-cart");
    private final By addToCartCardBtn = By.cssSelector(".productinfo a.add-to-cart"); // fallback (sometimes clickable)

    // Modal buttons after adding
    private final By continueShoppingBtn = By.xpath("//button[contains(normalize-space(),'Continue Shopping')]");
    private final By viewCartBtn = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAllProductsPageOpened() {
        waits.urlContains("/products");
        return waits.visible(allProductsTitle).isDisplayed();
    }

    public boolean isProductsListVisible() {
        return waits.visible(productsList).isDisplayed();
    }

    public ProductDetailsPage openFirstProduct() {
        click(firstViewProduct);
        return new ProductDetailsPage(driver);
    }

    public ProductsPage searchFor(String productName) {
        type(searchInput, productName);
        click(searchBtn);
        return this;
    }

    public boolean isSearchedProductsVisible() {
        return waits.visible(searchedProductsTitle).isDisplayed();
    }

    public boolean hasSearchResults() {
        return !driver.findElements(searchedProductsItems).isEmpty();
    }

    public boolean areAllResultsRelatedTo(String keyword) {
        var cards = driver.findElements(searchedProductsItems);
        if (cards.isEmpty()) return false;

        String lower = keyword.toLowerCase();

        for (var card : cards) {
            String name = card.findElement(productNameInCard).getText().toLowerCase();
            if (!name.contains(lower)) return false;
        }
        return true;
    }


    public ProductsPage addProductToCartByIndex(int index) {
        waits.visible(productsList); // ensure page loaded

        List<WebElement> cards = driver.findElements(productCards);
        if (cards.size() <= index) {
            throw new RuntimeException("Not enough products on page. Need index=" + index + " but size=" + cards.size());
        }

        WebElement card = cards.get(index);

        // Hover on card to reveal overlay
        new Actions(driver).moveToElement(card).perform();

        // Try overlay button first (most correct for TC8), fallback to card button
        clickAddToCartInsideCard(card);

        return this;
    }

    public ProductsPage clickContinueShopping() {
        waits.clickable(continueShoppingBtn).click();
        return this;
    }

    public CartPage clickViewCart() {
        waits.clickable(viewCartBtn).click();
        return new CartPage(driver);
    }

    // -------- helpers --------

    private void clickAddToCartInsideCard(WebElement card) {
        // We DO NOT use waits.visible(WebElement). We only use waits with By.
        // Here, we locate inside the already-found card.

        // 1) Prefer overlay add button
        if (hasElementInside(card, addToCartOverlayBtn)) {
            WebElement addBtn = card.findElement(addToCartOverlayBtn);
            safeHoverScrollAndClick(card, addBtn);
            return;
        }

        // 2) Fallback: productinfo button
        if (hasElementInside(card, addToCartCardBtn)) {
            WebElement addBtn = card.findElement(addToCartCardBtn);
            safeHoverScrollAndClick(card, addBtn);
            return;
        }

        throw new RuntimeException("Add to cart button not found inside product card.");
    }

    private boolean hasElementInside(WebElement root, By locator) {
        return !root.findElements(locator).isEmpty();
    }

    private void safeHoverScrollAndClick(WebElement card, WebElement button) {
        // Try click once, if intercepted then scroll card to center and retry once.
        new Actions(driver).moveToElement(card).perform();
        button.click();

    }


}
