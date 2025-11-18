package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class lab82 {
    public static void main(String[] args) {

        // Setup ChromeDriver automatically using WebDriverManager
        WebDriverManager.chromedriver().setup();

        // Create a Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Open a website
        driver.get("https://www.facebook.com");

        // Maximize the browser window
        driver.manage().window().maximize();

        // Optional: Print confirmation in console
        System.out.println("✅ Browser launched and maximized successfully.");

        // Close the browser
        driver.quit();
    }
}
