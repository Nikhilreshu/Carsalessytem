package com.dealership.ui;

import com.dealership.model.Car;
import com.dealership.model.Customer;
import com.dealership.model.Salesperson;
import com.dealership.model.User;
import com.dealership.repository.UserRepository;
import com.dealership.service.InventoryService;
import com.dealership.service.SaleService;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.sql.SQLException;
import java.util.List;

public class MainFrame extends JFrame {
    private final InventoryService inventoryService;
    private final SaleService saleService;
    private final UserRepository userRepository;
    private final User loggedInUser;
    private JTable carTable;
    private DefaultTableModel tableModel;

    public MainFrame(InventoryService inventoryService, SaleService saleService, UserRepository userRepository, User loggedInUser) {
        this.inventoryService = inventoryService;
        this.saleService = saleService;
        this.userRepository = userRepository;
        this.loggedInUser = loggedInUser;

        setTitle("Car Dealership System - Logged in as: " + loggedInUser.getName() + " (" + loggedInUser.getRole() + ")");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columnNames = {"VIN", "Make", "Model", "Year", "Price", "Available"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        carTable = new JTable(tableModel);
        carTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton refreshButton = new JButton("Refresh List");
        JButton addButton = new JButton("Add Car");
        JButton sellButton = new JButton("Sell Car");
        JButton buyButton = new JButton("Buy Car");

        addButton.setVisible(loggedInUser.getRole().equals("Administrator"));
        sellButton.setVisible(loggedInUser.getRole().equals("Salesperson"));
        buyButton.setVisible(loggedInUser.getRole().equals("Customer"));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(refreshButton);
        if (addButton.isVisible()) buttonPanel.add(addButton);
        if (sellButton.isVisible()) buttonPanel.add(sellButton);
        if (buyButton.isVisible()) buttonPanel.add(buyButton);

        add(new JScrollPane(carTable), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> refreshCarList());
        addButton.addActionListener(e -> openAddCarDialog());
        sellButton.addActionListener(e -> processSellCar());
        buyButton.addActionListener(e -> processBuyCar());

        refreshCarList();
    }

    private void openAddCarDialog() {
        AddCarDialog dialog = new AddCarDialog(this);
        dialog.setVisible(true);
        Car newCar = dialog.getNewCar();
        if (newCar != null) {
            try {
                inventoryService.addNewCar(newCar.getVin(), newCar.getMake(), newCar.getModel(), newCar.getYear(), newCar.getPrice());
                JOptionPane.showMessageDialog(this, "Car added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshCarList();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error Adding Car", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void processSellCar() {
        int selectedRow = carTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a car to sell.", "No Car Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String vin = (String) tableModel.getValueAt(selectedRow, 0);
        String customerId = JOptionPane.showInputDialog(this, "Enter the Customer ID for this sale:");
        if (customerId == null || customerId.trim().isEmpty()) {
            return;
        }
        User customerUser = userRepository.findById(customerId);
        if (customerUser == null || !(customerUser instanceof Customer)) {
            JOptionPane.showMessageDialog(this, "Invalid Customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Salesperson salesperson = (Salesperson) loggedInUser;
        Customer customer = (Customer) customerUser;
        boolean success = saleService.processSale(vin, customer, salesperson);
        if (success) {
            JOptionPane.showMessageDialog(this, "Sale processed successfully for customer " + customer.getName(), "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshCarList();
        } else {
            JOptionPane.showMessageDialog(this, "Sale could not be processed. The car may not be available.", "Sale Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void processBuyCar() {
        int selectedRow = carTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a car from the list to buy.", "No Car Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String vin = (String) tableModel.getValueAt(selectedRow, 0);
        String make = (String) tableModel.getValueAt(selectedRow, 1);
        String model = (String) tableModel.getValueAt(selectedRow, 2);
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to buy the " + make + " " + model + "?", "Confirm Purchase", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            Customer customer = (Customer) loggedInUser;
            // In a real system, a salesperson would be assigned. We'll use a placeholder.
            Salesperson salesperson = new Salesperson("sales01", "Default Salesperson");
            boolean success = saleService.processSale(vin, customer, salesperson);
            if (success) {
                JOptionPane.showMessageDialog(this, "Purchase successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshCarList();
            } else {
                JOptionPane.showMessageDialog(this, "Sale could not be processed. The car may not be available.", "Sale Failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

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