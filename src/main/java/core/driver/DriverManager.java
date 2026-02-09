package core.driver;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> WEB = new ThreadLocal<>();
    private static final ThreadLocal<AppiumDriver> MOBILE = new ThreadLocal<>();

    public static WebDriver getWebDriver() {
        return WEB.get();
    }

    public static AppiumDriver getMobileDriver() {
        return MOBILE.get();
    }

    public static void setWebDriver(WebDriver driver) {
        WEB.set(driver);
    }

    public static void setMobileDriver(AppiumDriver driver) {
        MOBILE.set(driver);
    }

    public static void quit() {
        if (WEB.get() != null) WEB.get().quit();
        if (MOBILE.get() != null) MOBILE.get().quit();
        WEB.remove();
        MOBILE.remove();
    }
}
