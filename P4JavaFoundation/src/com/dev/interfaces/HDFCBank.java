package com.dev.interfaces;

public class HDFCBank implements Bank, RBI {

	@Override
	public void credit() {
		System.out.println("HDFC - Credit method");
	}

	@Override
	public void debit() {
		System.out.println("HDFC - Debit method");
	}

	@Override
	public void calculateInterest() {
		System.out.println("HDFC - Calculate Interest method");
	}
	
	public void fundTxnNEFT() {
		System.out.println("HDFC - Fund transfer using any NEFT");
	}
	
	public void payUtilityBill() {
		System.out.println("HDFC - Pay Utility Bill");
	}
	
	public void checkMinBalance() {
		System.out.println("The minimum balance is: " + minBalance);
	}

	@Override
	public void guidelines() {
		System.out.println("HDFC - Overriden guidelines method");
	}

	@Override
	public void fiGuidelines() {
		System.out.println("HDFC - Overriden Financial guidelines method");
	}

}
