package com.atm;

import java.sql.*;

public class ATMService {

	public static boolean createUser(String accNo, int pin, String name) {
	    try (Connection con = DBConnection.getConnection()) {

	        // Check if account already exists
	        String checkSql = "SELECT account_no FROM users WHERE account_no=?";
	        PreparedStatement checkPs = con.prepareStatement(checkSql);
	        checkPs.setString(1, accNo);
	        ResultSet rs = checkPs.executeQuery();

	        if (rs.next()) {
	            return false; // Account already exists
	        }

	        String sql = "INSERT INTO users (account_no, pin, name, balance) VALUES (?, ?, ?, ?)";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, accNo);
	        ps.setInt(2, pin);
	        ps.setString(3, name);
	        ps.setDouble(4, 0);

	        ps.executeUpdate();
	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

    public static boolean validateUser(String accNo, int pin) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE account_no=? AND pin=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accNo);
            ps.setInt(2, pin);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static double checkBalance(String accNo) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT balance FROM users WHERE account_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static void deposit(String accNo, double amount) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE users SET balance = balance + ? WHERE account_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean withdraw(String accNo, double amount) {
        double balance = checkBalance(accNo);

        if (amount > balance) {
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE users SET balance = balance - ? WHERE account_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
