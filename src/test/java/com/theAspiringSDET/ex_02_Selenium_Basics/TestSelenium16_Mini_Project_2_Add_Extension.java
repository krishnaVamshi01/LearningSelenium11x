package com.theAspiringSDET.ex_02_Selenium_Basics;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.io.File;

public class TestSelenium16_Mini_Project_2_Add_Extension {
    @Description("Options Class")
    @Test
    public void test_Selenium01() throws Exception {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--window-size=1920,1080");
        chromeOptions.addExtensions(new File("src/test/java/com/theAspiringSDET/ex_02_Selenium_Basics/adblocker-crx.crx"));

        Thread.sleep(5000); // Just for testing, avoid in production


        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.youtube.com");

        Thread.sleep(5000); // Just for testing, avoid in production



        driver.manage().deleteAllCookies();
        driver.quit();


    }
}