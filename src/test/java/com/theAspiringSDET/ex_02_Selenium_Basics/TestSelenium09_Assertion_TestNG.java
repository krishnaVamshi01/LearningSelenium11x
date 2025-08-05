package com.theAspiringSDET.ex_02_Selenium_Basics;

import com.theAspiringSDET.CommonToAll;
import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
// entry point for all assertThat methods and utility methods (e.g. entry)
import static org.assertj.core.api.Assertions.*;

public class TestSelenium09_Assertion_TestNG extends CommonToAll {

    @Description("Open the URL")
    @Test
    public void test_Selenium01() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.google.com");


        // AssertJ Validation
        assertThat(driver.getCurrentUrl()).isNotBlank().isNotNull().isEqualTo("https://www.google.com/");

        driver.quit();

    }
}