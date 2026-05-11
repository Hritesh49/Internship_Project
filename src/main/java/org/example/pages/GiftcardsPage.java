package org.example.pages;

import org.example.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class GiftcardsPage extends BasePage {

    public GiftcardsPage(WebDriver driver){

        super(driver);
    }

    @FindBy(id = "denomination")
    private WebElement amount;

    @FindBy(id = "quantity")
    private WebElement quantity;

    @FindBy(xpath = "//div[@data-index='2']//img")
    private WebElement chooseWishImage;

    @FindBy(xpath = "//*[@id='sender-details']//*[@id='firstname']")
    private WebElement sender_firstName;

    @FindBy(xpath = "//*[@id='sender-details']//*[@id='lastname']")
    private WebElement sender_lastName;

    @FindBy(xpath = "//*[@id='sender-details']//*[@id='email']")
    private WebElement sender_Email;

    @FindBy(xpath = "//*[@id='sender-details']//*[@id='telephone']")
    private WebElement sender_mobileNumber;

    @FindBy(xpath = "//*[@id='receiver-details']//*[@id='firstname']")
    private WebElement receiver_firstName;

    @FindBy(xpath = "//*[@id='receiver-details']//*[@id='lastname']")
    private WebElement receiver_lastName;

    @FindBy(xpath = "//*[@id='receiver-details']//*[@id='email']")
    private WebElement receiver_Email;

    @FindBy(xpath = "//*[@id='receiver-details']//*[@id='giftMessage']")
    private WebElement receiver_msg;

    @FindBy(xpath = "//button[normalize-space()='PREVIEW E-GIFT-CARD']")
    private WebElement previewButton;

    @FindBy(xpath ="//div[contains(text(),'Enter valid Email ID')]")
    private WebElement errorEmailMsg;

    @FindBy(xpath = "//div[contains(text(),'Enter valid Mobile Number')]")
    private WebElement errorNumMsg;

    public void openGiftCardPage(){

        HomePage home =
                new HomePage(driver);

        home.goToGiftcardsPage();

        utils.switchToNew();

        utils.visible(amount);

        log.info("Gift Card Page Opened");
    }

    public void fillGiftCardDetails(
            String amt,
            String qty
    ){

        utils.type(amount, amt);

        utils.type(quantity, qty);

        log.info("Gift Card Details Entered");
    }

    public void selectTheme(){

        utils.scrollIntoView(chooseWishImage);

        utils.clickByJS(chooseWishImage);

        log.info("Theme Selected");
    }

    public void fillSenderDetails(
            String firstName,
            String lastName,
            String email,
            String mobile
    ){

        utils.type(sender_firstName, firstName);

        utils.type(sender_lastName, lastName);

        utils.type(sender_Email, email);

        utils.type(sender_mobileNumber, mobile);

        log.info("Sender Details Entered");
    }

    public void fillReceiverDetails(
            String firstName,
            String lastName,
            String email,
            String msg
    ){

        utils.type(receiver_firstName, firstName);

        utils.type(receiver_lastName, lastName);

        utils.type(receiver_Email, email);

        utils.type(receiver_msg, msg);

        utils.scrollIntoView(previewButton);

        log.info("Receiver Details Entered");
    }

    public String validateEmail(){

        try {

            utils.visible(errorEmailMsg);

            return "Invalid Email ID";
        }

        catch (TimeoutException e){

            return "Valid Email ID";
        }
    }

    public String validateMobile(){

        try {

            utils.visible(errorNumMsg);

            return "Invalid Mobile Number";
        }

        catch (TimeoutException e){

            return "Valid Mobile Number";
        }
    }
}