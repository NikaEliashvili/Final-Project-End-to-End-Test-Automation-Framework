package framework.api.tests;

import framework.api.base.ApiBaseTest;
import framework.api.client.ApiClient;
import framework.api.model.ApiResponse;
import framework.api.config.ConfigManager;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("AutomationExercise")
@Feature("API - Login")
public class LoginApiTest extends ApiBaseTest {

    private final ApiClient client = new ApiClient();

    @Test(description = "API 7: POST Verify Login (valid)")
    public void api07_verifyLogin_valid() {
        String email = ConfigManager.get("api.user.email");
        String pass  = ConfigManager.get("api.user.password");

        var res = client.verifyLogin(email, pass);
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 200);
    }

    @Test(description = "API 8: POST Verify Login without email parameter (responseCode=400)")
    public void api08_verifyLogin_missingEmail_400() {
        var res = client.verifyLoginMissingEmail("123456");
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 400);
    }

    @Test(description = "API 9: DELETE Verify Login (responseCode=405)")
    public void api09_verifyLogin_delete_405() {
        var res = client.deleteVerifyLogin();
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 405);
    }

    @Test(description = "API 10: POST Verify Login invalid details (responseCode=404)")
    public void api10_verifyLogin_invalid_404() {
        String email = "notfound_" + System.currentTimeMillis() + "@mail.com";

        var res = client.verifyLogin(email, "wrong");
        Assert.assertEquals(res.getStatusCode(), 200);

        ApiResponse body = res.as(ApiResponse.class);
        Assert.assertEquals(body.responseCodeAsInt(), 404);
    }
}
