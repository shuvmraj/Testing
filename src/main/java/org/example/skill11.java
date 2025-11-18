package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class skill11 {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        // Some common "stealth" options (may help but not guaranteed)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().window().maximize();

            // 1) Open the site (Cloudflare challenge may appear)
            String baseUrl = "https://demo.opencart.com/";
            driver.get(baseUrl);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));

            // 2) Try to click the category directly first
            boolean clicked = false;
            try {
                WebElement phonesLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Phones & PDAs")));
                phonesLink.click();
                clicked = true;
            } catch (Exception e) {
                // Could not click (likely Cloudflare). We'll let the user solve challenge manually.
            }

            // 3) If Cloudflare challenge blocked us, ask the user to solve manually
            if (!clicked) {
                System.out.println("\n==> Cloudflare / human verification detected.");
                System.out.println("Please switch to the Chrome window that opened, complete the 'verify you are human' challenge,");
                System.out.println("then come back here and press ENTER in this console to continue the automated test.");
                new java.util.Scanner(System.in).nextLine(); // blocks until user presses Enter

                // after user hits Enter, try again to click the category (with a longer wait)
                try {
                    WebElement phonesLink = new WebDriverWait(driver, Duration.ofSeconds(20))
                            .until(ExpectedConditions.elementToBeClickable(By.linkText("Phones & PDAs")));
                    phonesLink.click();
                } catch (Exception ex) {
                    System.out.println("❌ Still couldn't find the category after verification. Exiting test.");
                    takeScreenshot(driver, "skill11_cannot_proceed.png");
                    driver.quit();
                    return;
                }
            }

            // 4) Now we should be on category page. Select sort option "Name (A - Z)"
            try {
                WebElement sortBy = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.presenceOfElementLocated(By.id("input-sort")));
                sortBy.sendKeys("Name (A - Z)");
            } catch (Exception e) {
                System.out.println("❌ Sort dropdown not found.");
                takeScreenshot(driver, "skill11_sort_not_found.png");
                driver.quit();
                return;
            }

            // 5) Capture the product names
            List<WebElement> phoneNamesElements = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='caption']/h4/a")));

            List<String> actualNames = new ArrayList<>();
            for (WebElement ele : phoneNamesElements) {
                actualNames.add(ele.getText().trim());
            }

            // 6) Compare with sorted copy
            List<String> expectedNames = new ArrayList<>(actualNames);
            Collections.sort(expectedNames, String.CASE_INSENSITIVE_ORDER);

            if (actualNames.equals(expectedNames)) {
                System.out.println("✅ Phones are sorted by Name (A-Z) correctly.");
            } else {
                System.out.println("❌ Phones are NOT sorted by Name correctly!");
                System.out.println("Actual Order:   " + actualNames);
                System.out.println("Expected Order: " + expectedNames);
                takeScreenshot(driver, "skill11_sort_mismatch.png");
            }

        } finally {
            // Close browser and exit
            driver.quit();
        }
    }

    // Helper: take screenshot
    private static void takeScreenshot(WebDriver driver, String filename) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = System.getProperty("user.dir") + File.separator + filename;
            FileUtils.copyFile(src, new File(path));
            System.out.println("Screenshot saved: " + path);
        } catch (IOException ioe) {
            System.out.println("Failed to save screenshot: " + ioe.getMessage());
        } catch (WebDriverException wde) {
            System.out.println("Failed to take screenshot: " + wde.getMessage());
        }
    }
}