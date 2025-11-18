package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class skill3 {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        options.setBinary("/Applications/Brave Browser.app/Contents/MacOS/Brave Browser");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.amazon.in/");
        System.out.println("Title: " + driver.getTitle());

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("sunglass for mens");
        driver.findElement(By.id("nav-search-submit-button")).submit();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,6000);");



    }
}