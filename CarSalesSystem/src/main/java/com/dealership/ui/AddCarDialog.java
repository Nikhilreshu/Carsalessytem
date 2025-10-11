package com.dealership.ui;

import com.dealership.model.Car;
import javax.swing.*;
import java.awt.*;

public class AddCarDialog extends JDialog {
    private JTextField vinField, makeField, modelField, yearField, priceField;
    private JButton saveButton, cancelButton;
    private Car newCar = null;

    public AddCarDialog(Frame parent) {
        super(parent, "Add New Car", true);

        // --- Create input fields ---
        vinField = new JTextField(15);
        makeField = new JTextField(15);
        modelField = new JTextField(15);
        yearField = new JTextField(15);
        priceField = new JTextField(15);

        // --- Layout the form using GridBagLayout for a clean look ---
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("VIN:"), gbc);
        gbc.gridx = 1; panel.add(vinField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Make:"), gbc);
        gbc.gridx = 1; panel.add(makeField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Model:"), gbc);
        gbc.gridx = 1; panel.add(modelField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("Year:"), gbc);
        gbc.gridx = 1; panel.add(yearField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("Price:"), gbc);
        gbc.gridx = 1; panel.add(priceField, gbc);

        // --- Create buttons ---
        saveButton = new JButton("Save");
        saveButton.addActionListener(e -> onSave());
        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        // --- Add panels to dialog ---
        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(parent);
    }

    private void onSave() {
        try {
            String vin = vinField.getText();
            String make = makeField.getText();
            String model = modelField.getText();
            int year = Integer.parseInt(yearField.getText());
            double price = Double.parseDouble(priceField.getText());

            // Basic validation
            if (vin.isEmpty() || make.isEmpty() || model.isEmpty()) {
                JOptionPane.showMessageDialog(this, "VIN, Make, and Model cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            this.newCar = new Car(vin, make, model, year, price);
            dispose(); // Close the dialog
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year and Price must be valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // This method allows the MainFrame to get the car object after the dialog closes
    public Car getNewCar() {
        return newCar;
    }
}