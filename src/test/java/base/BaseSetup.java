package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.example.factory.DriverFactory;
import org.example.utils.ConfigReader;
import org.example.utils.DriverManager;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseSetup {

    protected WebDriver driver;

    Logger log =
            LogManager.getLogger(
                    this.getClass()
            );

    @BeforeClass(alwaysRun = true)

    public void setup(){

        System.out.println(
                "\n===== TEST STARTED ====="
        );

        DriverFactory.initDriver();

        driver =
                DriverManager.getDriver();

        driver.get(
                ConfigReader.getProperty(
                        "baseUrl"
                )
        );

        log.info(
                "Browser launched successfully"
        );
    }

    @AfterClass(alwaysRun = true)

    public void tearDown(){

        if(driver != null){

            driver.quit();

            log.info(
                    "Browser closed"
            );
        }
    }
}