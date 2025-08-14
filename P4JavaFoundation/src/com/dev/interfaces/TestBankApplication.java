package com.dev.interfaces;

public class TestBankApplication {
	
	boolean bool;

	public static void main(String[] args) {
		
		TestBankApplication t = new TestBankApplication();
		
		System.out.println(t.bool);

		HDFCBank hdfc = new HDFCBank();
		hdfc.credit();
		hdfc.debit();
		hdfc.calculateInterest();
		hdfc.checkMinBalance();
		hdfc.defaultMethodDemo();
		hdfc.guidelines();
		hdfc.fiGuidelines();

		System.out.println("\n-----------------------------------\n");
		Bank.staticMethodDemo();
		System.out.println("\n-----------------------------------\n");
		
		ICICIBank icici = new ICICIBank();
		icici.credit();
		icici.debit();
		icici.calculateInterest();
		icici.defaultMethodDemo();

		System.out.println("\n-----------------------------------\n");
		
		RBI hdfc1 = new HDFCBank();
		hdfc1.fiGuidelines();
		hdfc1.guidelines();
		
		System.out.println("\n-----------------------------------\n");
		
		FinancialInstitution hdfc2 = new HDFCBank();
		hdfc2.fiGuidelines();
		

	}

}
