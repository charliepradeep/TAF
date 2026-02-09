package base;

import core.driver.mobile.MobileDriverFactory;
import core.driver.web.BrowserType;
import core.driver.web.WebDriverFactory;
import core.driver.DriverManager;
import core.enums.AutomationType;
import core.report.ReportManager;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ExcelUtil;

import java.io.IOException;

public class BaseTest {


    protected AutomationType automationType;

    @DataProvider(name = "loginData")
    public Object[][] dataProviderMethod() throws IOException {
        String path = System.getProperty("user.dir") + "/src/test/resources/testdata/TestData.xlsx";
        return ExcelUtil.readExcel(path, "LoginData");
    }

    @Parameters({"automationType"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("MOBILE") String type) {

        automationType = AutomationType.valueOf(type.toUpperCase());
        ReportManager.startTest();

        switch (automationType) {

            case WEB -> {
                var driver = WebDriverFactory.create(BrowserType.CHROME);
                DriverManager.setWebDriver(driver);
            }

            case MOBILE -> {
                var driver = MobileDriverFactory.create();
                DriverManager.setMobileDriver(driver);
            }

            case API -> {

            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        if (!result.isSuccess()) {
            ReportManager.captureFailure(
                    result.getMethod().getMethodName()
            );
        }

        DriverManager.quit();
        ReportManager.endTest();
    }
}
