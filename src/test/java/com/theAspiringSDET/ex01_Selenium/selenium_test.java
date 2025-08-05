package com.theAspiringSDET.ex01_Selenium;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class selenium_test {

    @Test
    public void vwologin(){

        ChromeDriver chromeDriver = new ChromeDriver();
        chromeDriver.get("https://app.vwo.com/#/login");
        System.out.println("Browser opened Succesfully");

//        chromeDriver.findElement().sendKeys("admin@admin.com");
        chromeDriver.quit();
        System.out.println("Browser Closed Succesfully");
    }
}
