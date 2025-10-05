package com.dealership;

import com.dealership.model.User;
import com.dealership.repository.CarRepository;
import com.dealership.repository.MySqlCarRepositoryImpl;
import com.dealership.repository.MySqlUserRepositoryImpl;
import com.dealership.repository.UserRepository;
import com.dealership.service.InventoryService;
import com.dealership.ui.LoginDialog;
import com.dealership.ui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // --- Setup your services and repositories ---
        UserRepository userRepository = new MySqlUserRepositoryImpl();
        CarRepository carRepository = new MySqlCarRepositoryImpl();
        InventoryService inventoryService = new InventoryService(carRepository);

        // --- Launch the Login Dialog ---
        SwingUtilities.invokeLater(() -> {
            // First, show the login dialog
            LoginDialog loginDialog = new LoginDialog(null, userRepository);
            loginDialog.setVisible(true);

            // After the login dialog is closed, get the user
            User loggedInUser = loginDialog.getLoggedInUser();

            // If login was successful, show the main frame
            if (loggedInUser != null) {
                MainFrame frame = new MainFrame(inventoryService, loggedInUser);
                frame.setVisible(true);
            } else {
                // If login failed or was cancelled, exit the application
                System.exit(0);
            }
        });
    }
}