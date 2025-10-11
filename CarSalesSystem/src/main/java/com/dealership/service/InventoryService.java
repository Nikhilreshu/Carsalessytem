package com.dealership.service;

import com.dealership.model.Car;
import com.dealership.repository.CarRepository;
import java.sql.SQLException; // Import SQLException
import java.util.List;

public class InventoryService {
    private final CarRepository carRepository;

    public InventoryService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void addNewCar(String vin, String make, String model, int year, double price) throws SQLException { // <-- UPDATED
        Car car = new Car(vin, make, model, year, price);
        carRepository.addCar(car);
        System.out.println("SERVICE: New car added to inventory: " + car);
    }

    public Car findCarByVin(String vin) {
        return carRepository.findByVin(vin);
    }

    public List<Car> search(String query) {
        return carRepository.searchAvailableCarsByMakeOrModel(query);
    }
}