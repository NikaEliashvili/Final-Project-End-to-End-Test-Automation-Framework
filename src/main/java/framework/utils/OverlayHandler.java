package framework.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OverlayHandler {

    private final WebDriver driver;

    // Common patterns: overlays, modal backdrops, ad containers, iframes
    private final By[] possibleOverlays = new By[] {
            By.cssSelector(".modal-backdrop"),
            By.cssSelector(".modal"),
            By.cssSelector("iframe[id^='aswift_']"),   // common Google ads iframes
            By.cssSelector("iframe[title*='advertisement' i]"),
            By.cssSelector("iframe[src*='doubleclick' i]"),
            By.cssSelector("div[id*='ad' i]"),
            By.cssSelector("div[class*='ad' i]")
    };

    public OverlayHandler(WebDriver driver) {
        this.driver = driver;
    }

    /** Try to close or hide overlays without using Thread.sleep */
    public void dismissIfPresent() {
        // 1) try clicking "X" close buttons if they exist
        tryClickCloseButtons();

        // 2) if still blocking, hide common overlay elements via JS
        hideOverlaysByJs();
    }

    private void tryClickCloseButtons() {
        // Common close patterns: button with X, aria-label close, etc.
        By[] closeButtons = new By[] {
                By.cssSelector("button[aria-label='Close']"),
                By.cssSelector("button[title='Close']"),
                By.cssSelector(".close"),
                By.cssSelector("button.close"),
                By.xpath("//button[contains(.,'×') or contains(.,'X') or contains(.,'Close')]")
        };

        for (By close : closeButtons) {
            try {
                var elements = driver.findElements(close);
                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                    elements.get(0).click();
                }
            } catch (Exception ignored) {
            }
        }
    }

    private void hideOverlaysByJs() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (By overlay : possibleOverlays) {
            try {
                var elements = driver.findElements(overlay);
                for (WebElement el : elements) {
                    if (el.isDisplayed()) {
                        js.executeScript(
                                "arguments[0].style.setProperty('display','none','important');" +
                                        "arguments[0].style.setProperty('visibility','hidden','important');" +
                                        "arguments[0].style.setProperty('pointer-events','none','important');",
                                el
                        );
                    }
                }
            } catch (Exception ignored) {
            }
        }
    }

    /** Optional: wait until overlays are gone (explicit wait, still no sleep) */
    public void waitUntilNotBlocking(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".modal-backdrop")));
        } catch (Exception ignored) {}
    }
}
