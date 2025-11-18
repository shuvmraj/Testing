package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class lab91 {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void verifyTitle() {
        String actualTitle = driver.getTitle();
        String expectedTitle = "Facebook – log in or sign up";
        Assert.assertEquals(actualTitle, expectedTitle, "❌ Title does not match!");
        System.out.println("✅ Title Verified: " + actualTitle);
    }

    @Test(priority = 2)
    public void verifyURL() {
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("facebook.com"), "❌ URL does not contain 'facebook.com'");
        System.out.println("✅ URL Verified: " + currentURL);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
