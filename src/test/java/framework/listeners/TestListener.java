package framework.listeners;

import framework.driver.DriverManager;
import framework.utils.AllureAttachments;
import org.testng.*;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        if (DriverManager.getDriver() != null) {
            AllureAttachments.attachScreenshot("UI Failure Screenshot", DriverManager.getDriver());
            AllureAttachments.attachText("Failed Test", result.getName());
        }
    }
}
