package org.example;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.*;
import java.util.Scanner;
import javax.imageio.ImageIO;
import javax.swing.*;

public class skill8 {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/svv";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Shubham@16";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            int c;
            do {
                System.out.println("Enter your choice\n" +
                        "1 - Save Species Details\n" +
                        "2 - Display All Species Details\n" +
                        "3 - Display Specific Species Detail\n" +
                        "4 - Exit");

                c = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (c) {
                    case 1:
                        saveAndDisplaySpeciesDetails(conn, scanner);
                        break;
                    case 2:
                        displayAllSpeciesDetails(conn);
                        break;
                    case 3:
                        System.out.print("Enter the name of the species to display: ");
                        String speciesName = scanner.nextLine();
                        displaySpecificSpeciesDetail(conn, speciesName);
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a valid choice.");
                }
            } while (c != 4);

        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    private static void saveAndDisplaySpeciesDetails(Connection conn, Scanner scanner)
            throws SQLException, IOException {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Category (animal/plant): ");
        String category = scanner.nextLine();

        System.out.print("Enter Image Path (.jpg): ");
        String imagePath = scanner.nextLine();

        System.out.print("Enter Description File Path (.txt): ");
        String descriptionFilePath = scanner.nextLine();

        byte[] imageBytes = Files.readAllBytes(Paths.get(imagePath));
        String description = new String(Files.readAllBytes(Paths.get(descriptionFilePath)));

        saveSpeciesDetails(conn, name, category, imageBytes, description);

        System.out.println("Species details saved successfully.");
        displayAllSpeciesDetails(conn);
    }

    private static void saveSpeciesDetails(Connection conn, String name, String category,
                                           byte[] image, String description) throws SQLException {
        String insertQuery = "INSERT INTO Species (Name, Category, Image, Description_File) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
            pstmt.setString(1, name);
            pstmt.setString(2, category);
            pstmt.setBytes(3, image);
            pstmt.setString(4, description);
            pstmt.executeUpdate();
        }
    }

    private static void displayAllSpeciesDetails(Connection conn) throws SQLException, IOException {
        String selectQuery = "SELECT * FROM Species";
        try (PreparedStatement pstmt = conn.prepareStatement(selectQuery)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                displaySpeciesRecord(rs);
            }
        }
    }

    private static void displaySpecificSpeciesDetail(Connection conn, String speciesName)
            throws SQLException, IOException {
        String selectQuery = "SELECT * FROM Species WHERE Name = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(selectQuery)) {
            pstmt.setString(1, speciesName);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                displaySpeciesRecord(rs);
            } else {
                System.out.println("No species found with the name: " + speciesName);
            }
        }
    }

    private static void displaySpeciesRecord(ResultSet rs) throws SQLException, IOException {
        String name = rs.getString("Name");
        String category = rs.getString("Category");
        byte[] imageBytes = rs.getBytes("Image");
        String description = rs.getString("Description_File");

        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.println();

        // Display the image in a JFrame
        BufferedImage img = ImageIO.read(new ByteArrayInputStream(imageBytes));
        ImageIcon icon = new ImageIcon(img);
        JFrame frame = new JFrame("Species: " + name);
        frame.setLayout(new FlowLayout());
        frame.setSize(300, 300);
        JLabel lbl = new JLabel(icon);
        frame.add(lbl);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}