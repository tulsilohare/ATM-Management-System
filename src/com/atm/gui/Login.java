package com.atm.gui;

import com.atm.ATMService;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField accField;
    private JPasswordField pinField;

    public Login() {
        setTitle("ATM Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Account No
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Account No:"), gbc);

        gbc.gridx = 1;
        accField = new JTextField(15);
        panel.add(accField, gbc);

        // PIN
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("PIN:"), gbc);

        gbc.gridx = 1;
        pinField = new JPasswordField(15);
        panel.add(pinField, gbc);

        // Login Button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> login());
        panel.add(loginBtn, gbc);

        add(panel);
        setVisible(true);
    }

    private void login() {
        String accNo = accField.getText();
        String pinText = new String(pinField.getPassword());

        if (accNo.isEmpty() || pinText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter all fields");
            return;
        }

        int pin = Integer.parseInt(pinText);

        if (ATMService.validateUser(accNo, pin)) {
            dispose();
            new ATMFrame(accNo);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Account or PIN");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
