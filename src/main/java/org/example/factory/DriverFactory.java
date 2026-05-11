package org.example.factory;

import org.example.utils.ConfigReader;
import org.example.utils.DriverManager;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {

    public static void initDriver(){

        String execution =
                ConfigReader.getProperty("execution");

        String browser =
                ConfigReader.getProperty("browser");

        WebDriver driver;

        ChromeOptions options =
                new ChromeOptions();

        options.addArguments("--start-maximized");

        try {

            if(execution.equalsIgnoreCase("grid")){

                driver =
                        new RemoteWebDriver(

                                new URL(
                                        ConfigReader.getProperty(
                                                "gridUrl"
                                        )
                                ),

                                options
                        );
            }

            else {

                driver =
                        new ChromeDriver(options);
            }

            DriverManager.setDriver(driver);
        }

        catch (MalformedURLException e){

            throw new RuntimeException(e);
        }
    }
}