package com.dev.collectionsdemo;

public class Account {
	
	private int accNo;
	private double balance;
	
	public Account(int accNo, double balance) {
		super();
		this.accNo = accNo;
		this.balance = balance;
	}

	public int getAccNo() {
		return accNo;
	}

	public double getBalance() {
		return balance;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void getDetails() {
		System.out.print("Account Number: " + accNo + "\nBalance: " + balance);
	}

}
