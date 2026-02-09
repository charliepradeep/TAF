package core.driver.mobile;

import core.config.ConfigManager;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.MutableCapabilities;

import java.util.Map;

public final class MobileCapabilityFactory {

    private static final String PLATFORM =
            ConfigManager.get("mobile.platform").toUpperCase();

    private MobileCapabilityFactory() {}

    public static MutableCapabilities getOptions() {

        MobilePlatformType platform = MobilePlatformType.valueOf(PLATFORM);

        return switch (platform) {
            case ANDROID -> buildAndroidOptions();
            case IOS -> buildIOSOptions();
        };
    }

    // -------------------- ANDROID --------------------

    private static UiAutomator2Options buildAndroidOptions() {

        UiAutomator2Options options = new UiAutomator2Options();

        applyCommon(options);
        applyAndroidSpecific(options);

        return options;
    }

    // -------------------- IOS --------------------

    private static XCUITestOptions buildIOSOptions() {

        XCUITestOptions options = new XCUITestOptions();

        applyCommon(options);
        applyIOSSpecific(options);

        return options;
    }

    // -------------------- COMMON --------------------

    private static void applyCommon(MutableCapabilities options) {

        Map<String, String> commonCaps = Map.of(
                "platformName", ConfigManager.get("mobile.platform"),
                "deviceName", ConfigManager.get("mobile.device.name"),
                "platformVersion", ConfigManager.get("mobile.platform.version"),
                "newCommandTimeout", "300",
                "noReset", ConfigManager.get("mobile.no.reset")
        );

        commonCaps.forEach(options::setCapability);

        ConfigManager.getOptional("mobile.appPath")
                .ifPresent(app -> options.setCapability("app", app));

        ConfigManager.getOptional("mobile.browser")
                .ifPresent(browser -> options.setCapability("browserName", browser));
    }

    // -------------------- ANDROID SPECIFIC --------------------

    private static void applyAndroidSpecific(UiAutomator2Options options) {

        Map<String, String> androidCaps = Map.of(
                "appium:appPackage", ConfigManager.get("mobile.app.package"),
                "appium:appActivity", ConfigManager.get("mobile.app.activity")
        );

        androidCaps.forEach(options::setCapability);
    }

    // -------------------- IOS SPECIFIC --------------------

    private static void applyIOSSpecific(XCUITestOptions options) {

        Map<String, String> iosCaps = Map.of(
                "bundleId", ConfigManager.get("ios.bundleId"),
                "udid", ConfigManager.get("ios.udid"),
                "xcodeOrgId", ConfigManager.get("ios.xcodeOrgId"),
                "xcodeSigningId", "iPhone Developer"
        );

        iosCaps.forEach(options::setCapability);
    }
}