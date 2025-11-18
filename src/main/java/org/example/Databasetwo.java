package org.example;

import java.sql.*;
import java.util.Scanner;

public class Databasetwo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/SVV"; // replace testdb with your db name
        String user = "root"; // your MySQL username
        String pass = "Shubham@16"; // your MySQL password

        try {
            // 1. Connect to database
            Connection con = DriverManager.getConnection(url, user, pass);
            Statement stmt = con.createStatement();

            // 3. Take input
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter number of items Harisha bought: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            // 4. Insert values
            String insertSQL = "INSERT INTO sales (item_id, item_name, cost) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertSQL);
            for (int i = 1; i <= n; i++) {
                System.out.println("Enter details for item " + i + ":");
                System.out.print("Item ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Item Name: ");
                String name = sc.nextLine();
                System.out.print("Item Cost: ");
                double cost = sc.nextDouble();
                sc.nextLine();

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setDouble(3, cost);

                ps.executeUpdate();
            }

            // 5. Fetch all items
            ResultSet rs = stmt.executeQuery("SELECT * FROM sales");
            System.out.println("\nItems in sales table:");
            while (rs.next()) {
                System.out.println(rs.getInt("item_id") + " | " +
                        rs.getString("item_name") + " | " +
                        rs.getDouble("cost"));
            }

            // 6. Calculate total cost
            ResultSet rs2 = stmt.executeQuery("SELECT SUM(cost) AS total_cost FROM sales");
            if (rs2.next()) {
                System.out.println("\nTotal Cost of items: " + rs2.getDouble("total_cost"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}