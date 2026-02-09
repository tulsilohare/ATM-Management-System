package com.atm;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);


		System.out.println("===== ATM MANAGEMENT SYSTEM =====");
		System.out.print("Enter Account Number: ");
		String accNo = sc.next();
		System.out.print("Enter PIN: ");
		int pin = sc.nextInt();


		if (!ATMService.validateUser(accNo, pin)) {
		System.out.println("Invalid Account or PIN");
		return;
		}


		while (true) {
		System.out.println("\n1. Check Balance");
		System.out.println("2. Deposit");
		System.out.println("3. Withdraw");
		System.out.println("4. Exit");
		System.out.print("Choose option: ");
		


int choice = sc.nextInt();
switch (choice) {
case 1:
System.out.println("Balance: " + ATMService.checkBalance(accNo));
break;
case 2:
System.out.print("Enter amount: ");
ATMService.deposit(accNo, sc.nextDouble());
break;
case 3:
System.out.print("Enter amount: ");
ATMService.withdraw(accNo, sc.nextDouble());
break;
case 4:
System.out.println("Thank you for using ATM");
return;
default:
System.out.println("Invalid choice");
}
}
}
		
	

}
