package com.dealership.repository;

import com.dealership.model.Car;
import com.dealership.util.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlCarRepositoryImpl implements CarRepository {

    @Override
    public void addCar(Car car) throws SQLException { // <-- UPDATED
        String sql = "INSERT INTO cars (vin, make, model, year, price, is_available) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, car.getVin());
            pstmt.setString(2, car.getMake());
            pstmt.setString(3, car.getModel());
            pstmt.setInt(4, car.getYear());
            pstmt.setDouble(5, car.getPrice());
            pstmt.setBoolean(6, car.isAvailable());
            pstmt.executeUpdate();
        } // <-- catch block removed
    }

    @Override
    public Car findByVin(String vin) {
        String sql = "SELECT * FROM cars WHERE vin = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, vin);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Car car = new Car(
                        rs.getString("vin"),
                        rs.getString("make"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getDouble("price")
                );
                car.setAvailable(rs.getBoolean("is_available"));
                return car;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void update(Car car) {
        String sql = "UPDATE cars SET make = ?, model = ?, year = ?, price = ?, is_available = ? WHERE vin = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, car.getMake());
            pstmt.setString(2, car.getModel());
            pstmt.setInt(3, car.getYear());
            pstmt.setDouble(4, car.getPrice());
            pstmt.setBoolean(5, car.isAvailable());
            pstmt.setString(6, car.getVin());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Car> searchAvailableCarsByMakeOrModel(String query) {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars WHERE is_available = true AND (make LIKE ? OR model LIKE ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + query + "%");
            pstmt.setString(2, "%" + query + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Car car = new Car(
                        rs.getString("vin"),
                        rs.getString("make"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getDouble("price")
                );
                car.setAvailable(rs.getBoolean("is_available"));
                cars.add(car);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cars;
    }
}