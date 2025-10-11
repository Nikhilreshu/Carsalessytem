package com.dealership.service;

import com.dealership.model.Car;
import com.dealership.model.Customer;
import com.dealership.model.Sale;
import com.dealership.model.Salesperson;
import com.dealership.repository.CarRepository;
import com.dealership.repository.SaleRepository;

public class SaleService {
    private final CarRepository carRepository;
    private final SaleRepository saleRepository;

    public SaleService(CarRepository carRepository, SaleRepository saleRepository) {
        this.carRepository = carRepository;
        this.saleRepository = saleRepository;
    }

    public boolean processSale(String vin, Customer customer, Salesperson salesperson) {
        Car car = carRepository.findByVin(vin);

        if (car == null || !car.isAvailable()) {
            System.out.println("SERVICE ERROR: Car " + vin + " is not available for sale.");
            return false;
        }

        // 1. Mark car as sold
        car.setAvailable(false);
        carRepository.update(car);

        // 2. Create and save the sale record
        Sale sale = new Sale(car, customer, salesperson, car.getPrice());
        saleRepository.save(sale);

        System.out.println("SERVICE: Sale processed successfully for VIN " + vin);
        return true;
    }
}