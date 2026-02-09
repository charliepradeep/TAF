package tests.mobile;

import base.BaseTest;
import core.driver.DriverManager;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MessageTest extends BaseTest {

    @BeforeMethod
    public void navigate() {
        DriverManager.getMobileDriver();
    }

    @Test
    public void checkMessageFlow() {


    }
}
