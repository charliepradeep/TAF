package core.driver.impl.mobile;

import core.config.ConfigManager;
import core.driver.mobile.MobileDriver;
import core.driver.mobile.MobileCapabilityFactory;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

import java.net.URL;

public class AndroidDriverManager implements MobileDriver {

    @Override
    public AppiumDriver create() {
        try {
            URL serverUrl = new URL(ConfigManager.get("appium.server.url"));
            return new AndroidDriver(serverUrl, MobileCapabilityFactory.getOptions());
        } catch (Exception e) {
            throw new RuntimeException("Android driver init failed", e);
        }
    }
}