package framework.api.tests;

import framework.api.base.ApiBaseTest;
import framework.api.client.ApiClient;
import framework.api.model.ApiResponse;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("AutomationExercise")
@Feature("API - Brands")
public class BrandsApiTest extends ApiBaseTest {

    private final ApiClient client = new ApiClient();

    @Test(description = "API 3: Get All Brands List")
    public void api03_getBrandsList() {
        var res = client.getBrandsList();
        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(description = "API 4: PUT To All Brands List (responseCode=405)")
    public void api04_putBrandsList_405() {
        var res = client.putBrandsList();
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 405);
    }
}
