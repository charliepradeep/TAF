package core.zentrawait;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.function.Function;

/**
 * SmartWait
 * ----------
 * Centralized wait abstraction for Web & Mobile
 * Handles:
 *  - Visibility
 *  - Clickability
 *  - Presence
 *  - Stale element retries
 *  - Basic scrolling
 */
public class SmartWait {

    private final WebDriver driver;
    private final FluentWait<WebDriver> wait;

    private static final int DEFAULT_TIMEOUT = 20;
    private static final int DEFAULT_POLLING = 500;

    public SmartWait(WebDriver driver) {
        this.driver = driver;
        this.wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(DEFAULT_TIMEOUT))
                .pollingEvery(Duration.ofMillis(DEFAULT_POLLING))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    /* =========================
       Visibility
       ========================= */

    public WebElement untilVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement untilVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /* =========================
       Clickability
       ========================= */

    public WebElement untilClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement untilClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /* =========================
       Presence
       ========================= */

    public WebElement untilPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /* =========================
       Text / Attribute
       ========================= */

    public boolean untilTextPresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    /* =========================
       Custom Condition
       ========================= */

    public <T> T until(Function<WebDriver, T> condition) {
        return wait.until(condition);
    }

    /* =========================
       Scrolling
       ========================= */

    public void scrollTo(By locator) {
        WebElement element = untilPresent(locator);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /* =========================
       Page Load
       ========================= */

    public void untilPageLoaded() {
        wait.until(webDriver ->
                ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
    }
}
