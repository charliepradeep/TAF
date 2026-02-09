package tests.web;

import base.BaseTest;
import core.config.ConfigManager;
import core.driver.DriverManager;
import core.strings.StringManager;
import core.strings.StringType;
import flows.HomeFlow;
import flows.LoginFlow;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

public class LoginTest extends BaseTest {


    @BeforeMethod
    public void navigate() {
        DriverManager.getWebDriver()
                .get(ConfigManager.get("app.url"));
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username,String password) {
        new LoginFlow()
                .loginAs(username, password);
        new HomeFlow().verifyHomePage(StringManager.get(StringType.WEB, "home", "home.title.text"), StringManager.get(StringType.WEB, "home", "home.post.content"));
    }
}