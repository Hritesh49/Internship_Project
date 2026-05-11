package tests;

import base.BaseSetup;
import org.example.pages.GiftcardsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)

public class GiftCardTest extends BaseSetup {

    GiftcardsPage giftPage;

    @BeforeMethod(alwaysRun = true)
    public void init(){

        giftPage =
                new GiftcardsPage(driver);
    }

    @Test(
            dataProvider = "giftCardData",
            dataProviderClass = DataProviders.class,
            groups = {"regression"}
    )
    public void validateGiftCard(

            String amount,
            String quantity,
            String senderFirst,
            String senderLast,
            String senderEmail,
            String senderMobile,
            String receiverEmail,
            String receiverMsg

    ){

        giftPage.openGiftCardPage();

        giftPage.fillGiftCardDetails(
                amount,
                quantity
        );

        giftPage.selectTheme();

        giftPage.fillSenderDetails(
                senderFirst,
                senderLast,
                senderEmail,
                senderMobile
        );

        giftPage.fillReceiverDetails(
                "Adam",
                "Gilchrist",
                receiverEmail,
                receiverMsg
        );

        String emailValidation =
                giftPage.validateEmail();

        Assert.assertEquals(
                emailValidation,
                "Valid Email ID"
        );

        String mobileValidation =
                giftPage.validateMobile();

        Assert.assertEquals(
                mobileValidation,
                "Valid Mobile Number"
        );
    }
}