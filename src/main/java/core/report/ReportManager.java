package core.report;

import core.driver.DriverManager;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtil;

import java.nio.charset.StandardCharsets;

/**
 * Central reporting abstraction for Web, Mobile and API
 * Uses Allure as the reporting engine
 */
public final class ReportManager {

    private ReportManager() {
        // utility class
    }

    /* =======================
       Test Lifecycle Hooks
       ======================= */

    public static void startTest() {
        // Allure lifecycle handled by TestNG listener
        // Method kept for extensibility
    }

    public static void endTest() {
        // Reserved for future cleanup
    }

    /* =======================
       Step & Info Logging
       ======================= */

    public static void logStep(String message) {
        Allure.step(message);
    }

    public static void logInfo(String message) {
        Allure.addAttachment(
                "INFO",
                "text/plain",
                message
        );
    }

    public static void logJson(String name, String json) {
        Allure.addAttachment(
                name,
                "application/json",
                json,
                ".json"
        );
    }

    /* =======================
       Failure Handling
       ======================= */

    public static void captureFailure(String testName) {
        attachScreenshot();
        attachPageSource();
    }

    /* =======================
       Attachments
       ======================= */

    @Attachment(value = "Screenshot", type = "image/png")
    private static byte[] attachScreenshot() {
        return ScreenshotUtil.capture();
    }

    @Attachment(value = "Page Source", type = "text/html")
    private static byte[] attachPageSource() {

        WebDriver driver = DriverManager.getWebDriver();

        if (driver != null) {
            return driver.getPageSource()
                    .getBytes(StandardCharsets.UTF_8);
        }
        return new byte[0];
    }
}
