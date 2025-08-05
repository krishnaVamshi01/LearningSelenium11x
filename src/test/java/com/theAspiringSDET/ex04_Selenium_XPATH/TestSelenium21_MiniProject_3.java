package com.theAspiringSDET.ex04_Selenium_XPATH;

import io.qameta.allure.Owner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium21_MiniProject_3 {

    @Owner("krishna Vamshi !")
    @Test
    public void test_katalon_void() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://katalon-demo-cura.herokuapp.com/");

        WebElement Appointment_login = driver.findElement(By.xpath("//a[@id='btn-make-appointment']"));

        Appointment_login.click();

//        driver.getCurrentUrl();

        WebElement Enter_UserName_XPATH= driver.findElement(By.xpath("//input[@id='txt-username']"));
        Enter_UserName_XPATH.sendKeys("John Doe");

        WebElement Enter_Password_XPATH= driver.findElement(By.xpath("//input[@id='txt-password']"));
        Enter_Password_XPATH.sendKeys("ThisIsNotAPassword");


        WebElement Click_on_Login_Buttton_Xpath = driver.findElement(By.xpath("//button[@id='btn-login']"));
        Click_on_Login_Buttton_Xpath.click();

        Thread.sleep(3000);

        Assert.assertEquals(driver.getCurrentUrl() ,"https://katalon-demo-cura.herokuapp.com/#appointment");



        driver.quit();



    }
}
