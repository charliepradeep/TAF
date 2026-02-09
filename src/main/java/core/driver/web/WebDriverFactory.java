package core.driver.web;

import core.config.ConfigManager;
import core.driver.impl.web.ChromeDriverManager;
import core.driver.impl.web.FirefoxDriverManager;
import org.openqa.selenium.WebDriver;

import java.net.URL;
import java.util.EnumMap;
import java.util.Map;

public final class WebDriverFactory {

    private static final Map<BrowserType, BrowserDriver> DRIVER_MAP =
            new EnumMap<>(BrowserType.class);

    static {
        DRIVER_MAP.put(BrowserType.CHROME, new ChromeDriverManager());
        DRIVER_MAP.put(BrowserType.FIREFOX, new FirefoxDriverManager());
    }

    private WebDriverFactory() {}

    public static WebDriver create(BrowserType browser) {
        BrowserDriver driverCreator = DRIVER_MAP.get(browser);

        if (driverCreator == null) {
            throw new RuntimeException("Unsupported browser: " + browser);
        }

        boolean remote = Boolean.parseBoolean(ConfigManager.get("remote"));

        try {
            if (remote) {
                URL gridUrl = new URL(ConfigManager.get("grid.url"));
                return driverCreator.createRemote(gridUrl);
            } else {
                return driverCreator.createLocal();
            }
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
            throw new RuntimeException("Driver creation failed", e);
        }
    }
}
