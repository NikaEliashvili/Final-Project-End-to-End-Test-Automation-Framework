package framework.api.client;

import framework.api.specs.RequestSpecFactory;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiClient {

    public Response getProductsList() {
        return given()
                .spec(RequestSpecFactory.defaultSpec())
                .when().get("/productsList");
    }

    public Response postProductsList() {
        return given()
                .spec(RequestSpecFactory.defaultSpec())
                .when().post("/productsList");
    }

    public Response getBrandsList() {
        return given()
                .spec(RequestSpecFactory.defaultSpec())
                .when().get("/brandsList");
    }

    public Response putBrandsList() {
        return given()
                .spec(RequestSpecFactory.defaultSpec())
                .when().put("/brandsList");
    }

    public Response searchProduct(String search) {
        return given()
                .spec(RequestSpecFactory.formSpec())
                .formParam("search_product", search)
                .when().post("/searchProduct");
    }

    public Response searchProductNoParams() {
        return given()
                .spec(RequestSpecFactory.formSpec())
                .when().post("/searchProduct");
    }

    public Response verifyLogin(String email, String password) {
        return given()
                .spec(RequestSpecFactory.formSpec())
                .formParam("email", email)
                .formParam("password", password)
                .when().post("/verifyLogin");
    }

    public Response verifyLoginMissingEmail(String password) {
        return given()
                .spec(RequestSpecFactory.formSpec())
                .formParam("password", password)
                .when().post("/verifyLogin");
    }

    public Response deleteVerifyLogin() {
        return given()
                .spec(RequestSpecFactory.defaultSpec())
                .when().delete("/verifyLogin");
    }
}
