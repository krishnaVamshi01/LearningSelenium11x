package com.theAspiringSDET.ex_02_Selenium_Basics;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestSelenium07_Selenium_Commands {
    @Test
    public void TestMethod1(){


        ChromeDriver driver = new ChromeDriver();
        driver.get("https://cxfusion.ai/");

        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getPageSource());


        driver.quit();


    }
}
