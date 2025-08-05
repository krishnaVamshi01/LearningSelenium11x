package com.theAspiringSDET.ex01_Selenium;


import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestSelenium01 {

  

        @Test
        public void test_openVWOLoginPage(){
            ChromeDriver chromeDriver = new ChromeDriver();
            chromeDriver.get("https://app.vwo.com");
            chromeDriver.quit();
    }
}
