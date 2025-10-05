package com.dealership.repository;

import com.dealership.model.Car;
import java.util.List;

public interface CarRepository {
    void addCar(Car car);
    Car findByVin(String vin);
    void update(Car car);
    List<Car> searchAvailableCarsByMakeOrModel(String query);
}