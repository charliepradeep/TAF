package flows;

import core.assertions.SoftAssertManager;
import core.report.ReportManager;
import org.testng.asserts.SoftAssert;

public abstract class BaseFlow {

    protected final SoftAssert softAssert;

    protected BaseFlow() {
        this.softAssert = SoftAssertManager.get();
    }
    protected void step(String message) {
        ReportManager.logStep(message);
    }

    protected void verifyAll() {
        softAssert.assertAll();
    }
}