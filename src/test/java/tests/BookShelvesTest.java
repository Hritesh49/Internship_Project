package tests;

import base.BaseSetup;
import org.example.pages.BookShelvesPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)

public class BookShelvesTest extends BaseSetup {

    BookShelvesPage bookPage;

    @BeforeMethod(alwaysRun = true)
    public void init(){

        bookPage =
                new BookShelvesPage(driver);
    }

    @Test(groups = {"smoke"})
    public void openBookPage(){

        bookPage.searchBookshelves();
    }

    @Test(
            dependsOnMethods = "openBookPage",
            groups = {"smoke"}
    )
    public void clickFilter(){

        String actualTitle =
                bookPage.openFilters();

        String expectedTitle =
                "Filter and Sort";

        Assert.assertEquals(
                actualTitle,
                expectedTitle,
                "Filter Button Failed"
        );
    }

    @Test(
            dependsOnMethods = "clickFilter",
            groups = {"regression"}
    )
    public void applyFilters(){

        bookPage.applyFilter("15000");
    }

    @Test(
            dependsOnMethods = "applyFilters",
            groups = {"regression"}
    )
    public void printTopProducts(){

        bookPage.topThreeProducts();
    }
}