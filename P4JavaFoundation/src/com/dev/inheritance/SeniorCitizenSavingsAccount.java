package com.dev.inheritance;

public class SeniorCitizenSavingsAccount extends SavingsAccount {
	
	private double additionalInterest;

	public SeniorCitizenSavingsAccount(String accountNumber, double balance, double rateOfInterest, double additionalInterest) {
		super(accountNumber, balance, rateOfInterest);
		this.additionalInterest = additionalInterest;
	}
	
	public void scInterest() {
		double interest = getBalance() * additionalInterest / 100;
		deposit(interest);
	}

}
