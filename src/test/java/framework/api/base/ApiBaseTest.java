package framework.api.base;

import framework.api.specs.RequestSpecFactory;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import org.testng.annotations.BeforeClass;

public abstract class ApiBaseTest {

    @BeforeClass(alwaysRun = true)
    public void setupApi() {
        // Force default JSON parsing even when API responds with wrong headers.
        RestAssured.defaultParser = Parser.JSON;
        RestAssured.registerParser("text/html", Parser.JSON);
        RestAssured.registerParser("text/html; charset=utf-8", Parser.JSON); // optional safety
    }
}
