package core.api;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

import static core.config.ConfigManager.get;

public final class ApiSpecFactory {

    private ApiSpecFactory() {}

    public static RequestSpecification defaultSpec() {

        return RestAssured.given()
                .baseUri(get("api.base.url"))
                .contentType("application/json")
                .accept("application/json")
                .filter(new ApiLogger());
    }
}

