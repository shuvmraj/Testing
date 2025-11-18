package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.sql.*;

public class Database {
    public static void main(String[] args) throws SQLException {
        String host = "localhost";
        String port = "3306";

        // Database connection
        Connection con = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/SVV", "root", "Shubham@16");
        Statement s = con.createStatement();
        ResultSet rs = s.executeQuery("select * from DETAILS where USERNAME='shuvmraj'");

        while (rs.next()) {
            // Selenium ChromeDriver setup
            WebDriver driver;
            WebDriverManager.chromedriver().setup(); // use Chrome driver
            driver = new ChromeDriver();

            // Open GitHub login page
            driver.get("https://www.github.com/login");

            // Fill login form
            driver.findElement(By.id("login_field")).sendKeys(rs.getString("username"));
            driver.findElement(By.id("password")).sendKeys(rs.getString("password"));

            // Print values from DB
            //System.out.println(rs.getString("username"));
            //System.out.println(rs.getString("password")); // keep string instead of int
        }
    }
}