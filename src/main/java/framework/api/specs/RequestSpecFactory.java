package framework.api.specs;

import framework.api.config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecFactory {
    private RequestSpecFactory() {}

    public static RequestSpecification defaultSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.get("api.baseUrl"))
                .log(LogDetail.ALL)
                .build();
    }

    public static RequestSpecification jsonSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.get("api.baseUrl"))
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    public static RequestSpecification formSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.get("api.baseUrl"))
                .setContentType("application/x-www-form-urlencoded")
                .log(LogDetail.ALL)
                .build();
    }
}
