package tests.api;

import base.BaseTest;
import flows.api.LoginApiFlow;

import org.testng.annotations.Test;

public class LoginApiTest extends BaseTest {

    @Test
    public void login_should_return_token() {
        new LoginApiFlow().login();
    }
}
