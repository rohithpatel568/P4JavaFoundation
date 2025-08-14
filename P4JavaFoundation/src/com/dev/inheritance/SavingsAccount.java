package com.dev.inheritance;

public class SavingsAccount extends Account {

	public SavingsAccount(String accountNumber, double balance, double rateOfInterest) {
		super(accountNumber, balance);
		this.rateOfInterest = rateOfInterest;
	}

	private double rateOfInterest;
	
	public double getInterestRate() { 
		return rateOfInterest;
	}
	
	public void addInterest() {
		double interest;
		double balance = getBalance();
		interest = balance * rateOfInterest / 100;
		deposit(interest);
	}
	
}
