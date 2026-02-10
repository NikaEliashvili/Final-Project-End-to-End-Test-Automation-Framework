package framework.api.tests;

import framework.api.base.ApiBaseTest;
import framework.api.client.ApiClient;
import framework.api.model.ApiResponse;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("AutomationExercise")
@Feature("API - Search")
public class SearchApiTest extends ApiBaseTest {

    private final ApiClient client = new ApiClient();

    @Test(description = "API 5: POST To Search Product (responseCode=200)")
    public void api05_searchProduct() {
        var res = client.searchProduct("top");
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 200);
    }

    @Test(description = "API 6: POST To Search Product without parameter (responseCode=400)")
    public void api06_searchProduct_missingParam_400() {
        var res = client.searchProductNoParams();
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 400);
    }
}
