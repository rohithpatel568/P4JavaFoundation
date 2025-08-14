package com.dev.polymorphism;

public class HandsOn {
	
	String accountHolderName;
	double initialDeposit;
	
	public HandsOn() {
		System.out.println("Account created");
	}
	
	public HandsOn(String accountHolderName) {
		this.accountHolderName = accountHolderName;
		System.out.println("Account created with Account Holder Name");
	}
	
	public HandsOn(String accountHolderName, double initialDeposit) {
		this(accountHolderName);
		this.initialDeposit = initialDeposit;
		System.out.println("Account created with Account Holder Name via constructor chaining and Initial Deposit");
	}

	public static void main(String[] args) {

		HandsOn obj = new HandsOn();
		
		HandsOn obj1 = new HandsOn("Temp Name 1");
		
		HandsOn obj2 = new HandsOn("Temp Name 2", 5689.32);
		

	}

}
