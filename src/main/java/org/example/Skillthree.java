package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Skillthree {
    public static void main(String[] args) {
        // Set up WebDriverManager for Chrome
        WebDriverManager.chromedriver().setup();

        // Set Brave browser as the binary
        ChromeOptions options = new ChromeOptions();
        options.setBinary("/Applications/Brave Browser.app/Contents/MacOS/Brave Browser");

        // Initialize driver with Brave options
        WebDriver driver = new ChromeDriver(options);

        // Use browser
        driver.get("https://www.amazon.in/");
        System.out.println("Title: " + driver.getTitle());

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphones");
        driver.findElement(By.id("nav-search-submit-button")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,8000);");
        js.executeScript("window.scrollBy(0,-2000);");

        // Optional: driver.quit();
    }
}
