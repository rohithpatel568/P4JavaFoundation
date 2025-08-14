package com.dev.inheritance;

public class OverDraftAccount extends Account{

	private double overDraftLimit;
	
	public OverDraftAccount(String accountNumber, double balance, double overDraftLimit) {
		super(accountNumber, balance);
		this.overDraftLimit = overDraftLimit;
		
	}

	public double getOverDraftLimit() {
		return overDraftLimit;
	}

	@Override
	public void withdraw(double amount) {
		if(amount > 0 && amount <= overDraftLimit + getBalance()) {
			super.withdraw(amount);
		}
	}


	
	
	
}
