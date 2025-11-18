package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionKeywords {
    public static WebDriver driver;

    public static void openBrowser(String browserName) {
        if (browserName.equalsIgnoreCase("Chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            System.out.println("Opened Chrome Browser");
        }
    }

    public static void navigate(String url) {
        driver.get(url);
        System.out.println("Navigated to: " + url);
    }

    public static void enterUsername(String object, String value) {
        WebElement username = driver.findElement(By.id("user_email_login")); // Example ID
        username.sendKeys(value);
        System.out.println("Entered Username: " + value);
    }

    public static void enterPassword(String object, String value) {
        WebElement password = driver.findElement(By.id("user_password"));
        password.sendKeys(value);
        System.out.println("Entered Password");
    }

    public static void clickLogin(String object, String value) {
        WebElement loginButton = driver.findElement(By.id("user_submit"));
        loginButton.click();
        System.out.println("Clicked Login Button");
    }

    public static void clickLogout(String object, String value) {
        try {
            WebElement logout = driver.findElement(By.xpath("//a[contains(text(),'Sign out')]"));
            logout.click();
            System.out.println("Clicked Logout Button");
        } catch (Exception e) {
            System.out.println("Logout button not found");
        }
    }

    public static void closeBrowser(String object, String value) {
        driver.quit();
        System.out.println("Closed Browser");
    }
}