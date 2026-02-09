package core.driver.impl.web;

import core.config.ConfigManager;
import core.driver.web.BrowserDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class ChromeDriverManager implements BrowserDriver {
    private ChromeOptions buildOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--disable-notifications",
                "--disable-infobars",
                "--disable-extensions",
                "--start-maximized"
        );

        if (Boolean.parseBoolean(ConfigManager.get("headless"))) {
            options.addArguments("--headless=new");
        }

        return options;
    }

    @Override
    public WebDriver createLocal() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver(buildOptions());
    }

    @Override
    public WebDriver createRemote(URL gridUrl) {
        return new RemoteWebDriver(gridUrl, buildOptions());
    }
}