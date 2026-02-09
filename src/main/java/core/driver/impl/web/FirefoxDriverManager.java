package core.driver.impl.web;

import core.config.ConfigManager;
import core.driver.web.BrowserDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class FirefoxDriverManager implements BrowserDriver {

    private FirefoxOptions buildOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1920", "--height=1080");

        if (Boolean.parseBoolean(ConfigManager.get("headless"))) {
            options.addArguments("--headless");
        }

        return options;
    }

    @Override
    public WebDriver createLocal() {
        WebDriverManager.firefoxdriver().setup();
        return new FirefoxDriver(buildOptions());
    }

    @Override
    public WebDriver createRemote(URL gridUrl) {
        return new RemoteWebDriver(gridUrl, buildOptions());
    }

}