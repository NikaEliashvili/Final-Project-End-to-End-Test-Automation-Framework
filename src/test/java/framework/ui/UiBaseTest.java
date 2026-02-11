package framework.ui;

import framework.driver.*;
import org.testng.annotations.*;

public class UiBaseTest {

    @BeforeMethod

    public void setUp() {
        DriverManager.setDriver(DriverFactory.createDriver());
    }

    @AfterMethod(alwaysRun = true)

    public void tearDown() {
        DriverManager.quitDriver();
    }
}
