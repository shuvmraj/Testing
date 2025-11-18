package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class skillfour {
    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone");
        driver.findElement(By.id("nav-search-submit-button")).click();

        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");

        Thread.sleep(2000);

        WebElement firstPriceElement = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]"));
        String firstPrice = firstPriceElement.getText();

        WebElement secondPriceElement = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[2]"));
        String secondPrice = secondPriceElement.getText();

        System.out.println("First Product Price: ₹" + firstPrice);
        System.out.println("Second Product Price: ₹" + secondPrice);

        if (firstPrice.equals(secondPrice)) {
            System.out.println("✅ Both products have the same price.");
        } else {
            System.out.println("❌ Prices are different.");
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot.toPath(), new File("amazon_price_comparison_" + timestamp + ".png").toPath());

        System.out.println("📸 Screenshot saved successfully!");

        // Close browser
        driver.quit();
    }
}