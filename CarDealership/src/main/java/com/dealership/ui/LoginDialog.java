package com.dealership.ui;

import com.dealership.model.User;
import com.dealership.repository.UserRepository;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {
    private JTextField tfUserId;
    private JButton btnLogin;
    private JButton btnCancel;
    private User loggedInUser;
    private final UserRepository userRepository;

    public LoginDialog(JFrame parent, UserRepository userRepository) {
        super(parent, "Login", true); // 'true' makes it a modal dialog
        this.userRepository = userRepository;

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints cs = new GridBagConstraints();
        cs.fill = GridBagConstraints.HORIZONTAL;

        JLabel lbUserId = new JLabel("User ID: ");
        cs.gridx = 0;
        cs.gridy = 0;
        cs.gridwidth = 1;
        panel.add(lbUserId, cs);

        tfUserId = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 0;
        cs.gridwidth = 2;
        panel.add(tfUserId, cs);

        btnLogin = new JButton("Login");
        btnLogin.addActionListener(e -> onLogin());

        btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> dispose());

        JPanel bp = new JPanel();
        bp.add(btnLogin);
        bp.add(btnCancel);

        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(bp, BorderLayout.PAGE_END);

        pack();
        setResizable(false);
        setLocationRelativeTo(parent);
    }

    private void onLogin() {
        String userId = tfUserId.getText();
        User user = userRepository.findById(userId);

        if (user != null) {
            loggedInUser = user;
            dispose(); // Close the login dialog
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid User ID.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            // clear username and password
            tfUserId.setText("");
            loggedInUser = null;
        }
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }
}