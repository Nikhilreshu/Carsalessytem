package com.dealership.model;

import java.time.LocalDate;

public class Sale {
    private final Car car;
    private final Customer customer;
    private final Salesperson salesperson;
    private final double salePrice;
    private final LocalDate saleDate;

    public Sale(Car car, Customer customer, Salesperson salesperson, double salePrice) {
        this.car = car;
        this.customer = customer;
        this.salesperson = salesperson;
        this.salePrice = salePrice;
        this.saleDate = LocalDate.now();
    }

    // Getters
    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
    public Salesperson getSalesperson() { return salesperson; }
    public double getSalePrice() { return salePrice; }
    public LocalDate getSaleDate() { return saleDate; }
}