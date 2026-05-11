package tests;

import base.BaseSetup;
import org.example.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends BaseSetup {

    HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void init(){

        homePage =
                new HomePage(driver);
    }

    @Test(groups = {"smoke", "regression"})
    public void testLivingMenu(){

        int actualOutput =
                homePage.getLivingMenuItemsList();

        Assert.assertTrue(
                actualOutput > 0,
                "Living Menu Fetch Failed"
        );
    }
}