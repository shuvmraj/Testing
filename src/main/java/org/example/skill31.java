package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class skill31 {
    public static void main(String[] args) {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Open Flipkart
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();

        // Close login popup if it appears
        try {
            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
        } catch (Exception e) {
            System.out.println("Login popup not found, continuing...");
        }

        // Print page title
        String pageTitle = driver.getTitle();
        System.out.println("Title: " + pageTitle);

        // Search for iphones
        driver.findElement(By.name("q")).sendKeys("iphones");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Scroll down and up
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,3000);");
        js.executeScript("window.scrollBy(0,-2000);");
    }
}