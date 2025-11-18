package org.example;

import java.sql.*;
import java.util.Scanner;

public class skill7 {
    public static void main(String[] args) {
        String host = "localhost";
        String port = "3306";
        String database = "SVV";
        String user = "root";
        String password = "Shubham@16";

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://" + host + ":" + port + "/" + database, user, password);
             Scanner sc = new Scanner(System.in)) {

            boolean continueProgram = true;

            while (continueProgram) {
                System.out.print("Do you want to (insert/update) student details? (insert/update/exit): ");
                String choice = sc.nextLine();

                if (choice.equalsIgnoreCase("insert")) {
                    // Insert new student
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Date of Birth (yyyy-mm-dd): ");
                    String dob = sc.nextLine();

                    String insertQuery = "INSERT INTO StudentSVV (Student_Name, Email, Date_of_Birth) VALUES (?, ?, ?)";
                    try (PreparedStatement psInsert = con.prepareStatement(insertQuery)) {
                        psInsert.setString(1, name);
                        psInsert.setString(2, email);
                        psInsert.setDate(3, Date.valueOf(dob));

                        int rowsInserted = psInsert.executeUpdate();
                        if (rowsInserted > 0) {
                            System.out.println("New student inserted successfully!");
                        } else {
                            System.out.println("Failed to insert student.");
                        }
                    }

                } else if (choice.equalsIgnoreCase("update")) {
                    // Update existing student
                    System.out.print("Enter Student ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    String checkQuery = "SELECT * FROM StudentSVV WHERE Student_ID=?";
                    try (PreparedStatement psCheck = con.prepareStatement(checkQuery)) {
                        psCheck.setInt(1, id);
                        ResultSet rs = psCheck.executeQuery();

                        if (rs.next()) {
                            System.out.print("Enter Student Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Email: ");
                            String email = sc.nextLine();

                            System.out.print("Enter Date of Birth (yyyy-mm-dd): ");
                            String dob = sc.nextLine();

                            String updateQuery = "UPDATE StudentSVV SET Student_Name=?, Email=?, Date_of_Birth=? WHERE Student_ID=?";
                            try (PreparedStatement psUpdate = con.prepareStatement(updateQuery)) {
                                psUpdate.setString(1, name);
                                psUpdate.setString(2, email);
                                psUpdate.setDate(3, Date.valueOf(dob));
                                psUpdate.setInt(4, id);

                                int rowsUpdated = psUpdate.executeUpdate();
                                if (rowsUpdated > 0) {
                                    System.out.println("Student details updated successfully!");
                                } else {
                                    System.out.println("Failed to update student details.");
                                }
                            }

                        } else {
                            System.out.println("Student ID not found.");
                        }
                    }

                } else if (choice.equalsIgnoreCase("exit")) {
                    continueProgram = false;
                } else {
                    System.out.println("Invalid choice. Please enter insert, update, or exit.");
                }
            }

            // Print all data from the table
            Statement s = con.createStatement();
            ResultSet rsAll = s.executeQuery("SELECT * FROM StudentSVV");

            System.out.println("\n--- All Student Data ---");
            while (rsAll.next()) {
                System.out.println("ID: " + rsAll.getInt("Student_ID") +
                        ", Name: " + rsAll.getString("Student_Name") +
                        ", Email: " + rsAll.getString("Email") +
                        ", DOB: " + rsAll.getDate("Date_of_Birth"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}