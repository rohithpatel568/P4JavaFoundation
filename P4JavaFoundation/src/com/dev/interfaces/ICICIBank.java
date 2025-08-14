package com.dev.interfaces;

public class ICICIBank implements Bank {

	@Override
	public void credit() {
		System.out.println("ICICI - Credit method");
	}

	@Override
	public void debit() {
		System.out.println("ICICI - Debit method");
	}

	@Override
	public void calculateInterest() {
		System.out.println("ICICI - Calculate Interest method");
	}

}
