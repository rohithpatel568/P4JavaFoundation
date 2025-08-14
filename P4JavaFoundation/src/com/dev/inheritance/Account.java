package com.dev.inheritance;

public class Account {

	private String accountNumber;
	private double balance;
	
	public Account(String accountNumber, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Amount deposited succesfully");
		} else {
			System.out.println("Amount cannot be deposited");
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && balance >= amount) {
			balance -= amount;
			System.out.println("Amount withdrawn successfully");
		} else {
			System.out.println("Amount cannot be withdrawn");
		}
	}

}
