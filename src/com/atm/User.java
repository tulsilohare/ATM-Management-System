package com.atm;

public class User {
	private String accountNo;
	private int pin;
	private String name;
	private double balance;


	public String getAccountNo() { return accountNo; }
	public void setAccountNo(String accountNo) { this.accountNo = accountNo; }


	public int getPin() { return pin; }
	public void setPin(int pin) { this.pin = pin; }


	public String getName() { return name; }
	public void setName(String name) { this.name = name; }


	public double getBalance() { return balance; }
	public void setBalance(double balance) { this.balance = balance; }
}
