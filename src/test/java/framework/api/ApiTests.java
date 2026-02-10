package framework.api;

import framework.api.base.ApiBaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Epic("AutomationExercise")
@Feature("API Tests")
public class ApiTests extends ApiBaseTest {

    private int bodyResponseCodeAsInt(io.restassured.response.Response response) {
        // API returns JSON like: {"responseCode":405,"message":"..."}
        // sometimes it can be string, so handle both.
        Object rc = response.jsonPath().get("responseCode");
        if (rc == null) return -1;
        if (rc instanceof Integer) return (Integer) rc;
        return Integer.parseInt(rc.toString().trim());
    }

    @Test(description = "API 1: Get All Products List")
    public void api01_getProductsList() {
        var res = given().when().get("/productsList").then().extract().response();
        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(description = "API 2: POST To All Products List (responseCode=405)")
    public void api02_postProductsList_405() {
        var res = given().when().post("/productsList").then().extract().response();
        Assert.assertEquals(res.getStatusCode(), 200); // actual HTTP
        Assert.assertEquals(bodyResponseCodeAsInt(res), 405); // expected by official doc :contentReference[oaicite:3]{index=3}
    }

    @Test(description = "API 3: Get All Brands List")
    public void api03_getBrandsList() {
        var res = given().when().get("/brandsList").then().extract().response();
        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(description = "API 4: PUT To All Brands List (responseCode=405)")
    public void api04_putBrandsList_405() {
        var res = given().when().put("/brandsList").then().extract().response();
        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(bodyResponseCodeAsInt(res), 405); // :contentReference[oaicite:4]{index=4}
    }

    @Test(description = "API 5: POST To Search Product (responseCode=200)")
    public void api05_searchProduct() {
        var res = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("search_product", "top")
                .when().post("/searchProduct")
                .then().extract().response();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(bodyResponseCodeAsInt(res), 200);
    }

    @Test(description = "API 6: POST To Search Product without parameter (responseCode=400)")
    public void api06_searchProduct_missingParam_400() {
        var res = given()
                .contentType("application/x-www-form-urlencoded")
                .when().post("/searchProduct")
                .then().extract().response();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(bodyResponseCodeAsInt(res), 400); // :contentReference[oaicite:5]{index=5}
    }

    @Test(description = "API 7: POST Verify Login (valid) - depends on real credentials")
    public void api07_verifyLogin_valid() {
        String email = "22100477@ibsu.edu.ge";
        String pass  = "22100477";



        var res = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("email", email)
                .formParam("password", pass)
                .when().post("/verifyLogin")
                .then().extract().response();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(bodyResponseCodeAsInt(res), 200); // user exists
    }

    @Test(description = "API 8: POST Verify Login without email parameter (responseCode=400)")
    public void api08_verifyLogin_missingEmail_400() {
        var res = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("password", "123456")
                .when().post("/verifyLogin")
                .then().extract().response();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(bodyResponseCodeAsInt(res), 400); // :contentReference[oaicite:6]{index=6}
    }

    @Test(description = "API 9: DELETE Verify Login (responseCode=405)")
    public void api09_verifyLogin_delete_405() {
        var res = given()
                .when().delete("/verifyLogin")
                .then().extract().response();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(bodyResponseCodeAsInt(res), 405); // :contentReference[oaicite:7]{index=7}
    }

    @Test(description = "API 10: POST Verify Login invalid details (responseCode=404)")
    public void api10_verifyLogin_invalid_404() {
        var res = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("email", "notfound_" + System.currentTimeMillis() + "@mail.com")
                .formParam("password", "wrong")
                .when().post("/verifyLogin")
                .then().extract().response();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(bodyResponseCodeAsInt(res), 404); // :contentReference[oaicite:8]{index=8}
    }
}
