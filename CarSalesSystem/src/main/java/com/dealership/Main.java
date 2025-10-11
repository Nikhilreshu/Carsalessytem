package com.dealership;

import com.dealership.model.User;
import com.dealership.repository.CarRepository;
import com.dealership.repository.MySqlCarRepositoryImpl;
import com.dealership.repository.MySqlSaleRepositoryImpl;
import com.dealership.repository.MySqlUserRepositoryImpl;
import com.dealership.repository.SaleRepository;
import com.dealership.repository.UserRepository;
import com.dealership.service.InventoryService;
import com.dealership.service.SaleService;
import com.dealership.ui.LoginDialog;
import com.dealership.ui.MainFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // --- Setup all your services and repositories ---
        UserRepository userRepository = new MySqlUserRepositoryImpl();
        CarRepository carRepository = new MySqlCarRepositoryImpl();
        SaleRepository saleRepository = new MySqlSaleRepositoryImpl();

        InventoryService inventoryService = new InventoryService(carRepository);
        SaleService saleService = new SaleService(carRepository, saleRepository);

        SwingUtilities.invokeLater(() -> {
            LoginDialog loginDialog = new LoginDialog(null, userRepository);
            loginDialog.setVisible(true);

            User loggedInUser = loginDialog.getLoggedInUser();

            if (loggedInUser != null) {
                MainFrame frame = new MainFrame(inventoryService, saleService, userRepository, loggedInUser);
                frame.setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}