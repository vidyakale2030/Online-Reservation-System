
package com.reservation.gui;

import com.reservation.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Online Reservation System - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 250));

        JLabel title = new JLabel("ONLINE RESERVATION SYSTEM");
        title.setBounds(65, 30, 330, 30);
        title.setFont(new Font("Arial", Font.BOLD, 19));
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(65, 100, 100, 25);
        panel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(170, 100, 180, 28);
        panel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(65, 150, 100, 25);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(170, 150, 180, 28);
        panel.add(passwordField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(150, 215, 130, 35);
        panel.add(loginButton);

        loginButton.addActionListener(e -> login());

        add(panel);
        setVisible(true);
    }

    private void login() {

        String username = usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter username and password."
            );

            return;
        }

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            JOptionPane.showMessageDialog(
                    this, "Login Successful!"
            );

            dispose();

            new ReservationFrame();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Invalid username or password!"
            );
        }
    }
}
