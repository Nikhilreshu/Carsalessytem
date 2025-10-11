package com.dealership.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    // Make sure your database is named 'car_dealership'
    private static final String URL = "jdbc:mysql://localhost:3306/car_dealership";
    private static final String USER = "root"; // <-- CHANGE THIS
    private static final String PASSWORD = "Deadpool_8754"; // <-- CHANGE THIS

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}