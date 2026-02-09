package pages;

import core.driver.DriverManager;
import core.zentrawait.SmartWait;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {

    protected WebDriver getWebDriver() {
        return DriverManager.getWebDriver();
    }

    protected AppiumDriver getMobileDriver() {
        return DriverManager.getMobileDriver();
    }

    protected WebDriver getActiveDriver() {
        return getWebDriver() != null
                ? getWebDriver()
                : getMobileDriver();
    }

    protected SmartWait zentraWait() {
        return new SmartWait(getActiveDriver());
    }

    /* ---------- Common Actions ---------- */

    protected void click(By locator) {
        zentraWait().untilClickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = zentraWait().untilVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String textOf(By locator) {
        return zentraWait().untilVisible(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return zentraWait().untilVisible(locator).isDisplayed();
    }

    protected void scrollTo(By locator) {
        zentraWait().scrollTo(locator);
    }
}
