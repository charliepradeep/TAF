package utils;

import core.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtil {

    private ScreenshotUtil() {}

    public static byte[] capture() {

        WebDriver webDriver = DriverManager.getWebDriver();
        AppiumDriver mobileDriver = DriverManager.getMobileDriver();

        Object activeDriver =
                webDriver != null ? webDriver : mobileDriver;

        if (activeDriver instanceof TakesScreenshot) {
            return ((TakesScreenshot) activeDriver)
                    .getScreenshotAs(OutputType.BYTES);
        }

        return new byte[0];
    }
}