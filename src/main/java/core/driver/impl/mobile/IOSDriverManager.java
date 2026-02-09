package core.driver.impl.mobile;

import core.config.ConfigManager;
import core.driver.mobile.MobileCapabilityFactory;
import core.driver.mobile.MobileDriver;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;

import java.net.URL;

public class IOSDriverManager implements MobileDriver {

    @Override
    public AppiumDriver create() {
        try {
            URL serverUrl = new URL(ConfigManager.get("appium.server"));
            return new IOSDriver(serverUrl, MobileCapabilityFactory.getOptions());
        } catch (Exception e) {
            throw new RuntimeException("iOS driver init failed", e);
        }
    }
}