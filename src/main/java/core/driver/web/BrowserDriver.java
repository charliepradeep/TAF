package core.driver.web;

import org.openqa.selenium.WebDriver;

import java.net.URL;

public interface BrowserDriver {
    WebDriver createLocal();
    WebDriver createRemote(URL gridUrl);
}