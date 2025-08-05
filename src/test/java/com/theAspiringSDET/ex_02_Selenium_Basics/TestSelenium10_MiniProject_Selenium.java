package com.theAspiringSDET.ex_02_Selenium_Basics;

import com.theAspiringSDET.CommonToAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium10_MiniProject_Selenium extends CommonToAll {

    @Test
    public void Test_Selenium01(){

        WebDriver driver =new ChromeDriver();
        openbrowser(driver , "https://katalon-demo-cura.herokuapp.com");

        if (driver.getPageSource().contains("CURA Healthcare Service")){
            System.out.println("Test Case Paased!");
            Assert.assertTrue(true);
        }
        else {
            Assert.fail("CURA Healthcare Service text is not visible");
            //throw new Exception("CURA Healthcare Service text is not visible");
        }

        closeBrowser(driver);


//        driver.get();

    }
}
