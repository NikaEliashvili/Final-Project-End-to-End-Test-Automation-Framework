package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Objects;

public class CartPage extends BasePage {

    private final By cartRows = By.cssSelector("tr .cart_product");
    private final By priceCells = By.cssSelector("td.cart_price p");
    private final By qtyBtns = By.cssSelector("td.cart_quantity button");
    private final By totalCells = By.cssSelector("td.cart_total p");
    private final By deleteButtons = By.cssSelector("a.cart_quantity_delete"); // X button



    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        waits.urlContains("/view_cart");
        return Objects.requireNonNull(driver.getCurrentUrl()).contains("/view_cart");
    }

    public int getCartItemCount() {
        return driver.findElements(cartRows).size();
    }

    public boolean hasPricesQuantitiesTotalsForAllItems() {
        List<?> prices = driver.findElements(priceCells);
        List<?> totals = driver.findElements(totalCells);

        List<?> qty = driver.findElements(qtyBtns);

        return !prices.isEmpty()
                && prices.size() == totals.size()
                && prices.size() == qty.size();
    }

    public boolean allTotalsLookValid() {
        var totals = driver.findElements(totalCells);
        if (totals.isEmpty()) return false;

        for (var el : totals) {
            String text = el.getText().trim();
            if (!text.contains("Rs.")) return false;
        }
        return true;
    }


    public boolean hasQuantity(int expectedQty) {
        var qtyEls = driver.findElements(qtyBtns);
        if (qtyEls.isEmpty()) return false;

        // TC9 adds only 1 product, so check first row
        String qtyText = qtyEls.get(0).getText().trim();
        return qtyText.equals(String.valueOf(expectedQty));
    }

    public CartPage removeFirstItem() {
        // wait until at least one delete button is present
        waits.visible(deleteButtons);
        driver.findElements(deleteButtons).get(0).click();
        return this;
    }

    public boolean isCartEmpty() {
        // If no rows exist, cart is empty
        return driver.findElements(cartRows).isEmpty();
    }


    public boolean waitUntilItemCountDecreases(int oldCount) {
        return waits.until(d -> getCartItemCount() < oldCount || isCartEmpty());
    }

}
