package com.atm.gui;

import com.atm.ATMService;

import javax.swing.*;
import java.awt.*;

public class ATMFrame extends JFrame {

    String accNo;

    public ATMFrame(String accNo) {
        this.accNo = accNo;

        setTitle("ATM Dashboard");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton balanceBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton exitBtn = new JButton("Exit");

        balanceBtn.addActionListener(e -> checkBalance());
        depositBtn.addActionListener(e -> deposit());
        withdrawBtn.addActionListener(e -> withdraw());
        exitBtn.addActionListener(e -> System.exit(0));

        setLayout(new GridLayout(4, 1, 10, 10));
        add(balanceBtn);
        add(depositBtn);
        add(withdrawBtn);
        add(exitBtn);

        setVisible(true);
    }

    private void checkBalance() {
        double bal = ATMService.checkBalance(accNo);
        JOptionPane.showMessageDialog(this, "Balance: ₹" + bal);
    }

    private void deposit() {
        String amt = JOptionPane.showInputDialog(this, "Enter amount:");

        // User clicked Cancel or closed dialog
        if (amt == null) {
            return;
        }

        // Empty input
        if (amt.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Amount cannot be empty");
            return;
        }

        try {
            double amount = Double.parseDouble(amt);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Enter a valid amount");
                return;
            }

            ATMService.deposit(accNo, amount);
            JOptionPane.showMessageDialog(this, "Amount Deposited Successfully");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter numbers only");
        }
    }

    private void withdraw() {
        String amt = JOptionPane.showInputDialog(this, "Enter amount:");

        if (amt == null || amt.trim().isEmpty()) {
            return;
        }

        try {
            double amount = Double.parseDouble(amt);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Enter valid amount");
                return;
            }

            boolean success = ATMService.withdraw(accNo, amount);

            if (!success) {
                JOptionPane.showMessageDialog(this, "Insufficient Balance");
            } else {
                JOptionPane.showMessageDialog(this, "Please collect your cash");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter numbers only");
        }
    }

}
