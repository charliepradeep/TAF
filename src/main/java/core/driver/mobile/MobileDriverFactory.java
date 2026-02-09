package core.driver.mobile;

import core.config.ConfigManager;
import core.driver.impl.mobile.AndroidDriverManager;
import core.driver.impl.mobile.IOSDriverManager;
import io.appium.java_client.AppiumDriver;

import java.util.EnumMap;
import java.util.Map;

public final class MobileDriverFactory {

    private static final Map<MobilePlatformType, MobileDriver> DRIVER_MAP =
            new EnumMap<>(MobilePlatformType.class);

    static {
        DRIVER_MAP.put(MobilePlatformType.ANDROID, new AndroidDriverManager());
        DRIVER_MAP.put(MobilePlatformType.IOS, new IOSDriverManager());
    }

    private MobileDriverFactory() {}

    public static AppiumDriver create() {
        MobilePlatformType platform =
                MobilePlatformType.valueOf(ConfigManager.get("mobile.platform").toUpperCase());

        MobileDriver driverCreator = DRIVER_MAP.get(platform);

        if (driverCreator == null) {
            throw new RuntimeException("Unsupported mobile platform: " + platform);
        }

        return driverCreator.create();
    }
}
