package core.api;

import io.restassured.response.Response;
import org.testng.Assert;

public final class ApiResponseValidator {

    private ApiResponseValidator() {}

    public static void statusCodeIs(int expected) {
        Assert.assertEquals(ApiContext.getResponse().getStatusCode(), expected);
    }

    public static void bodyContains(String jsonPath, String expected) {
        Assert.assertEquals(
                ApiContext.getResponse().jsonPath().getString(jsonPath),
                expected
        );
    }
}

