package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class skill5 {
    public static void main(String[] args) throws InterruptedException {
        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            // 1. Open Amazon
            driver.get("https://www.amazon.in/");
            driver.manage().window().maximize();

            // 2. Search for mobiles
            WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
            searchBox.sendKeys("mobile phones");
            driver.findElement(By.id("nav-search-submit-button")).click();
            Thread.sleep(3000);

            // 3. Click on first product
            WebElement firstProduct = driver.findElement(By.cssSelector("span.a-size-medium.a-color-base.a-text-normal"));
            firstProduct.click();
            Thread.sleep(3000);

            // Switch to new tab
            for (String tab : driver.getWindowHandles()) {
                driver.switchTo().window(tab);
            }

            // 4. Try to add 500 quantity
            WebElement qtyDropdown = driver.findElement(By.id("quantity"));
            qtyDropdown.click();
            Thread.sleep(2000);

            // Amazon usually allows max 10
            driver.findElement(By.xpath("//option[@value='10']")).click();
            Thread.sleep(2000);

            driver.findElement(By.id("add-to-cart-button")).click();
            Thread.sleep(3000);

            // Show user the limit message if available
            try {
                WebElement limitMessage = driver.findElement(By.xpath("//*[contains(text(),'limit')]"));
                System.out.println("Purchase limit found: " + limitMessage.getText());
            } catch (Exception e) {
                System.out.println("No explicit limit message displayed. Max allowed might be 10.");
            }

            // 5. Compare two product prices
            driver.navigate().to("https://www.amazon.in/s?k=mobile+phones");
            Thread.sleep(3000);

            List<WebElement> prices = driver.findElements(By.xpath("//span[@class='a-price-whole']"));

            if (prices.size() >= 2) {
                String price1 = prices.get(0).getText().replace(",", "");
                String price2 = prices.get(1).getText().replace(",", "");

                int p1 = Integer.parseInt(price1);
                int p2 = Integer.parseInt(price2);

                if (p1 > p2) {
                    System.out.println("Product 1 is costlier: " + p1 + " vs " + p2);
                } else {
                    System.out.println("Product 2 is costlier: " + p2 + " vs " + p1);
                }
            } else {
                System.out.println("Not enough products found to compare.");
            }

        } finally {
            driver.quit();
        }
    }
}