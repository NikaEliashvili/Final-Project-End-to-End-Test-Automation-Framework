package framework.api.tests;

import framework.api.base.ApiBaseTest;
import framework.api.client.ApiClient;
import framework.api.model.ApiResponse;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("AutomationExercise")
@Feature("API - Products")
public class ProductsApiTest extends ApiBaseTest {

    private final ApiClient client = new ApiClient();

    @Test(description = "API 1: Get All Products List")
    public void api01_getProductsList() {
        var res = client.getProductsList();
        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(description = "API 2: POST To All Products List (responseCode=405)")
    public void api02_postProductsList_405() {
        var res = client.postProductsList();
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 405);
    }
}
