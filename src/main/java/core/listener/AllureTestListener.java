package core.listener;

import core.report.ReportManager;
import io.qameta.allure.Allure;
import org.testng.*;

public class AllureTestListener implements ITestListener, ISuiteListener {

    @Override
    public void onTestFailure(ITestResult result) {
        ReportManager.captureFailure(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Allure.step("Test skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onStart(ISuite suite) {
        Allure.addAttachment(
                "Suite Started",
                suite.getName()
        );
    }

    @Override
    public void onFinish(ISuite suite) {
        Allure.addAttachment(
                "Suite Finished",
                suite.getName()
        );
    }
}

