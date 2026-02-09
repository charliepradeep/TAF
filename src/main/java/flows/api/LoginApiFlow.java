package flows.api;

import core.api.*;
import core.mapper.JsonDataMapper;
import core.models.LoginRequest;
import core.config.ConfigManager;
import io.restassured.response.Response;

public class LoginApiFlow {

    public void login() {

        LoginRequest request = JsonDataMapper.fromJson(
                "login.json",
                LoginRequest.class
        );

        Response response = ApiClient.request()
                .withBody(request)
                .post(ConfigManager.get("api.login.endpoint"));

        ApiAuthManager.setToken(response);
        ApiResponseValidator.statusCodeIs(200);
    }
}
