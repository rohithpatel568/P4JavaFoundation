package com.dev.interfaces;

public interface Bank {
	
	int minBalance = 1000; // by default this is static and final
	
//	abstract methods
	public void credit();
	public void debit();
	public void calculateInterest();
	
	public static void staticMethodDemo() {
		System.out.println("Static method inside Bank interface");
	}

	public default void defaultMethodDemo() {
		System.out.println("Default method inside Bank interface");
	}
	
	
}
