package framework.driver;

import framework.config.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver createDriver() {
        if (Config.browser().equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            // ======= WINDOW & MODE =======
            if (Config.headless()) {
                options.addArguments("--headless=new");
            } else {
                options.addArguments("--start-maximized"); // FULL SCREEN
            }

            // ======= AD / POPUP RELATED SETTINGS =======
            options.addArguments("--incognito");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--disable-gpu"); // stability for automation

            // ======= OPTIONAL: REDUCE GOOGLE ADS TRACKING =======
            options.addArguments("--disable-features=InterestCohort");
            options.addArguments("--disable-features=PrivacySandboxAdsAPIs");

            return new ChromeDriver(options);
        }

        // fallback (if someone sets another browser)
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }
}
