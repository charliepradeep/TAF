package core.retry;

import core.config.ConfigManager;
import io.qameta.allure.Allure;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private final int maxRetry =
            Integer.parseInt(ConfigManager.get("retry.count", "1"));

    @Override
    public boolean retry(ITestResult result) {

        if (retryCount < maxRetry) {
            retryCount++;

            Allure.label("flaky", "true");
            Allure.step("Retrying test: attempt " + retryCount);

            return true;
        }
        return false;
    }
}
