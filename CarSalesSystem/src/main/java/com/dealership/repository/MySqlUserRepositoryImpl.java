package com.dealership.repository;

import com.dealership.model.*;
import com.dealership.util.DatabaseConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MySqlUserRepositoryImpl implements UserRepository {
    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (user_id, name, role) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getUserId());
            pstmt.setString(2, user.getName());
            pstmt.setString(3, user.getRole());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Could not save user, they might already exist. " + e.getMessage());
        }
    }

    @Override
    public User findById(String userId) {
        String sql = "SELECT * FROM users WHERE user_id = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                String name = rs.getString("name");
                // Create the correct user subclass based on the role
                switch (role) {
                    case "Administrator":
                        return new Administrator(userId, name);
                    case "Salesperson":
                        return new Salesperson(userId, name);
                    case "Customer":
                        return new Customer(userId, name);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Return null if user not found
    }
}