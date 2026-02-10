package framework.utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.*;

import java.io.ByteArrayInputStream;

public class AllureAttachments {

    public static void attachText(String name, String text) {
        Allure.addAttachment(name, "text/plain", text);
    }

    public static void attachScreenshot(String name, WebDriver driver) {
        try {
            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(name, "image/png", new ByteArrayInputStream(bytes), ".png");
        } catch (Exception e) {
            attachText("Screenshot error", e.getMessage());
        }
    }
}
