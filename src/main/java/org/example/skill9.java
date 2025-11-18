package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class skill9 {
    public static void main(String[] args) throws IOException {

        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            // Open demo login page
            driver.get("https://the-internet.herokuapp.com/login");

            // Maximize window
            driver.manage().window().maximize();

            // Wait for username field
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement usernameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("username"))
            );

            // Enter login credentials
            usernameField.sendKeys("tomsmith");
            WebElement passwordField = driver.findElement(By.id("password"));
            passwordField.sendKeys("SuperSecretPassword!");

            // Click Login
            WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
            loginButton.click();

            // Wait for success message
            WebElement successMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".flash.success"))
            );

            if (successMessage.isDisplayed()) {
                System.out.println("Login Successful! Message: " + successMessage.getText());
            } else {
                System.out.println("Login Failed!");
            }

            // Scroll down (optional, like your Skill4 example)
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0, 300);");

            // Take screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File file = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(file, new File("./Screen/Skill9_Login.png"));
            System.out.println("********** Screenshot Captured **********");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}