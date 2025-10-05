package com.dealership.ui;

import com.dealership.model.Car;
import com.dealership.model.User; // Import User
import com.dealership.service.InventoryService;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private final InventoryService inventoryService;
    private final User loggedInUser; // Store the logged-in user
    private JTable carTable;
    private DefaultTableModel tableModel;

    // The constructor now accepts a User object
    public MainFrame(InventoryService inventoryService, User loggedInUser) {
        this.inventoryService = inventoryService;
        this.loggedInUser = loggedInUser; // Save the user

        setTitle("Car Dealership System - Logged in as: " + loggedInUser.getName() + " (" + loggedInUser.getRole() + ")");
        setSize(800, 600);
        // ... (rest of the setup is the same)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columnNames = {"VIN", "Make", "Model", "Year", "Price", "Available"};
        tableModel = new DefaultTableModel(columnNames, 0);
        carTable = new JTable(tableModel);

        JButton refreshButton = new JButton("Refresh List");
        JButton addButton = new JButton("Add Car");
        JButton buyButton = new JButton("Buy Car");
        
        // --- ROLE-BASED ACCESS CONTROL ---
        // Only show buttons appropriate for the user's role
        addButton.setVisible(loggedInUser.getRole().equals("Administrator"));
        buyButton.setVisible(loggedInUser.getRole().equals("Salesperson") || loggedInUser.getRole().equals("Customer"));


        JPanel buttonPanel = new JPanel();
        buttonPanel.add(refreshButton);
        if (addButton.isVisible()) buttonPanel.add(addButton); // Only add if visible
        if (buyButton.isVisible()) buttonPanel.add(buyButton);

        add(new JScrollPane(carTable), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> refreshCarList());
        
        // (Add Actions for addButton and buyButton are the same as before)
        // ...

        refreshCarList();
    }
    
    // The refreshCarList method is unchanged
    private void refreshCarList() {
        tableModel.setRowCount(0);
        List<Car> cars = inventoryService.search("");
        for (Car car : cars) {
            Object[] row = {
                    car.getVin(), car.getMake(), car.getModel(),
                    car.getYear(), car.getPrice(), car.isAvailable()
            };
            tableModel.addRow(row);
        }
    }
}