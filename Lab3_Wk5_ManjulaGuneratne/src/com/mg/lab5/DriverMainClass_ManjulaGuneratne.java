package com.mg.lab5;

import java.util.Scanner;

public class DriverMainClass_ManjulaGuneratne {

	public static void main(String[] args) {
		
		// Used to scan user inputs
		Scanner scan = new Scanner(System.in);
		
		// Regex is used in the BankAccount class to check if account number matches
		// a pattern similar to this "333-33-3333". If not an error is thrown
		System.out.print("Enter the account number: ");
		String acctNumber = scan.next();
	
		//Set the initial balance to $1500.00 as instructed
		// 3 Objects were created
		SavingsAccount_mg account1 = new SavingsAccount_mg(acctNumber, 1500.00);
		
		SavingsAccount_mg account2 = new SavingsAccount_mg(acctNumber, 1500.00);
		
		SavingsAccount_mg account3 = new SavingsAccount_mg(acctNumber, 1500.00);
		
		// Run 1 - Deposit $1000
		account1.deposit(1000);
		System.out.printf("This is the New Balance %f\n",account1.getBalance());
		
		// Run 2 - Withdraw $600
		account2.withdraw(600);
		System.out.printf("This is the New Balance %f\n",account2.getBalance());
		
		// Run 3 - Withdraw $2500
		account3.withdraw(2500);
		System.out.printf("This is the New Balance %f\n",account3.getBalance());
		
		// close scanner
		scan.close();
	}

}
