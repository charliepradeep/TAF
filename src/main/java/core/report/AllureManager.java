package core.report;

import io.qameta.allure.Attachment;
import utils.ScreenshotUtil;

public class AllureManager {


    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] attachScreenshot() {
        return ScreenshotUtil.capture();
    }
}
