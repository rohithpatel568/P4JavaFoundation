package com.dev.abstraction;

abstract class Account {
	
	static final long accNumber = 983483452;
	String accType = "Savings";
	
	public Account() {
		System.out.println("Constructor of Account Class");
	}
	
//	abstract method
	public abstract void transaction();
	
//	non-static method
	public void getIfscCode() {
		System.out.println("IFSC Code: IFSC748654");
	}
	
//	static method
	public static void method() {
		System.out.println("This is a static method");
	}
	
}

public class Bank extends Account {
	
	public Bank() {
		System.out.println("Constructor of Bank Class");
	}
	
	@Override
	public void transaction() {
		System.out.println("Fund Transaction");
	}
	
	/*public void getIfscCode() {
		System.out.println("IFSC Code: SBI748654");
	}*/
	
	public static void main(String[] args) {
		
		Account.method();
		
		Bank bank = new Bank();
		System.out.println("Account Number: " + accNumber);
		System.out.println("Account Type: " + bank.accType);
		bank.getIfscCode();
		bank.transaction();
		
		System.out.println("\n-------------------------------\n");
		
//		Up casting
		Account acc = new Bank();
		acc.getIfscCode();
		acc.transaction();
		
	}

}
