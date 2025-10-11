package com.dealership.repository;

import com.dealership.model.Car;
import java.sql.SQLException; // Add this import
import java.util.List;

public interface CarRepository {
    // Add "throws SQLException" to this method signature
    void addCar(Car car) throws SQLException;

    Car findByVin(String vin);
    void update(Car car);
    List<Car> searchAvailableCarsByMakeOrModel(String query);
}