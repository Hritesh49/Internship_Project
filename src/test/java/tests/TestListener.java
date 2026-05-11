package tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.utils.DriverManager;
import org.example.utils.ReqUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

public class TestListener
        extends TestListenerAdapter {

    Logger log =
            LogManager.getLogger(
                    TestListener.class
            );

    @Override
    public void onTestStart(
            ITestResult result
    ){

        log.info(
                "TEST STARTED : "
                        + result.getName()
        );
    }

    @Override
    public void onTestSuccess(
            ITestResult result
    ){

        log.info(
                "TEST PASSED : "
                        + result.getName()
        );
    }

    @Override
    public void onTestSkipped(
            ITestResult result
    ){

        log.warn(
                "TEST SKIPPED : "
                        + result.getName()
        );
    }

    @Override
    public void onTestFailure(
            ITestResult result
    ){

        WebDriver driver =
                DriverManager.getDriver();

        ReqUtils utils =
                new ReqUtils(driver);

        utils.screenShot(
                result.getName()
        );

        log.error(
                "TEST FAILED : "
                        + result.getName()
        );

        log.error(
                result.getThrowable()
        );
    }
}