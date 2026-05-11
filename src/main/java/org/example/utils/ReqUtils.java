package org.example.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class ReqUtils {

    private final WebDriver driver;

    private final WebDriverWait wait;

    private final Actions actions;

    public ReqUtils(WebDriver driver){

        this.driver = driver;

        this.wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20)
                );

        this.actions = new Actions(driver);
    }

    public WebElement visible(WebElement element) {

        return wait.until(
                ExpectedConditions.visibilityOf(element)
        );
    }

    public void click(WebElement element) {

        try {

            wait.until(
                    ExpectedConditions
                            .elementToBeClickable(element)
            ).click();
        }

        catch (ElementClickInterceptedException e) {

            clickByJS(element);
        }

        catch (StaleElementReferenceException e) {

            wait.until(
                    ExpectedConditions.refreshed(
                            ExpectedConditions
                                    .elementToBeClickable(element)
                    )
            ).click();
        }
    }

    public void clickByJS(WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                element
        );
    }

    public void type(
            WebElement element,
            CharSequence... keys
    ) {

        WebElement el = visible(element);

        el.clear();

        el.sendKeys(keys);
    }

    public void waitForVisibilityOfAll(
            List<WebElement> elements
    ){

        wait.until(
                ExpectedConditions
                        .visibilityOfAllElements(elements)
        );
    }

    public void hover(WebElement element) {

        actions.moveToElement(visible(element))
                .pause(Duration.ofSeconds(1))
                .perform();
    }

    public void actionClick(WebElement element){

        actions.moveToElement(element)
                .pause(Duration.ofMillis(500))
                .click()
                .perform();
    }

    public void scrollIntoView(WebElement element){

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        element
                );
    }

    public String getText(WebElement element){

        return visible(element).getText();
    }

    public void waitForPageLoad(){

        wait.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript(
                                "return document.readyState"
                        )
                        .equals("complete")
        );
    }

    public void switchToNew(){

        String current =
                driver.getWindowHandle();

        for(String handle : driver.getWindowHandles()){

            if(!handle.equals(current)){

                driver.switchTo().window(handle);

                break;
            }
        }
    }

    public void screenShot(String fileName){

        TakesScreenshot ts =
                (TakesScreenshot) driver;

        File source =
                ts.getScreenshotAs(OutputType.FILE);

        String projectPath =
                System.getProperty("user.dir");

        File destination =
                new File(
                        projectPath
                                + "/Visual_Output/"
                                + fileName
                                + ".png"
                );

        try {

            destination.getParentFile().mkdirs();

            FileHandler.copy(source, destination);
        }

        catch (IOException e) {

            e.printStackTrace();
        }
    }
}