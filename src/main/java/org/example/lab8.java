package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class lab8 {
    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open Facebook
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();

        try {
            // Enter invalid credentials
            driver.findElement(By.id("email")).sendKeys("wrongUser@example.com");
            driver.findElement(By.id("pass")).sendKeys("wrongPassword123");
            driver.findElement(By.name("login")).click();

            // Wait for error message to appear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(text(), 'connected to an account')]")
            ));

            // Print output in console
            System.out.println("✅ Test Passed: " + errorMsg.getText());

        } catch (Exception e) {
            System.out.println("❌ Test Failed: Error message not found.");
            System.out.println("Reason: " + e.getMessage());
        } finally {
            // Close browser
            driver.quit();
        }
    }
}
