package tests;

import org.example.utils.ExcelUtils;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "giftCardData")

    public Object[][] giftCardData(){

        String path =
                System.getProperty("user.dir")
                        + "/TestData/TestData.xlsx";

        ExcelUtils excel =
                new ExcelUtils(path, "GiftCard");

        return new Object[][]{

                {
                        excel.getCellData(1,0),
                        excel.getCellData(1,1),
                        excel.getCellData(1,2),
                        excel.getCellData(1,3),
                        excel.getCellData(1,4),
                        excel.getCellData(1,5),
                        excel.getCellData(1,6),
                        excel.getCellData(1,7)
                }
        };
    }
}