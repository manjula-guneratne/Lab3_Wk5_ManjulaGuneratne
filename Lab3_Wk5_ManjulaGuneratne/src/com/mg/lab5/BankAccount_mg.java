package com.mg.lab5;

public class BankAccount_mg {
	
	// Private fields cannot be accessed outside this class
	// Setting it final means the value can be only assigned to it Once!
	private final String accountNumber;
	// Setting it protected enables subclasses to access it directly
	protected double balance; 
	
	public BankAccount_mg(String accountNumber, double balance) {
		
		//Checking if the input matches the account number pattern
		// i.e e.g "333-33-3333"
		String regex = "^\\d{3}-\\d{2}-\\d{4}$";
		
		// Validating the account number
		if(accountNumber.matches(regex))		
			this.accountNumber = accountNumber;
		else
			throw new IllegalArgumentException("Invalid user Account Number"); //Error message

		if (balance < 0)
			throw new IllegalArgumentException("Initial amount negative"); //Error message
		
		this.balance = balance;
	}
	
	// Show the current account balance
	public double getBalance() {
		return balance;
	}
	
	// Deposit money into the account
	public void deposit(double amount) {
		if (amount <= 0)
            throw new IllegalArgumentException("Deposit must be positive");
		balance += amount;			
	}
	
	// Withdraw money from the account
	public void withdraw(double amount) {
		
		if(amount > balance)
			throw new IllegalArgumentException("Insufficient funds"); //Error message
		
		balance -= amount;				
	}	

}
