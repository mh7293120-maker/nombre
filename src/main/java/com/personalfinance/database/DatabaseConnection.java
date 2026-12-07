/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.database;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author marti
 */
public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Establish database connection
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                URL + "personal_finance",
                USER,
                PASSWORD
        );
    }

    // Create database and tables
    public static void initializeDatabase() {

        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement()) {

            // Create database
            statement.executeUpdate(
                    "CREATE DATABASE IF NOT EXISTS personal_finance"
            );

            System.out.println("Database created successfully!");

            // Create transactions table
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS personal_finance.transactions ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "type ENUM('INCOME','EXPENSE') NOT NULL,"
                    + "category VARCHAR(50) NOT NULL,"
                    + "description VARCHAR(150) NOT NULL,"
                    + "amount DECIMAL(12,2) NOT NULL,"
                    + "date DATE NOT NULL"
                    + ")"
            );

            // Create budgets table
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS personal_finance.budgets ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "category VARCHAR(50) NOT NULL,"
                    + "month CHAR(7) NOT NULL,"
                    + "limit_amount DECIMAL(12,2) NOT NULL,"
                    + "UNIQUE(category, month)"
                    + ")"
            );

            System.out.println("Tables created successfully!");

        } catch (SQLException e) {

            System.out.println("Database initialization failed!");
            e.printStackTrace();
        }
    }
}