package com.dev.inheritance;

public class TestBankApplication {

	public static void main(String[] args) {

		SavingsAccount sAcc = new SavingsAccount("SA1001", 1000.00, 5.0);
		
		sAcc.deposit(500.0);
		System.out.println("Balance: " + sAcc.getBalance());
		
		sAcc.addInterest();
		System.out.println("Balance: " + sAcc.getBalance());
		
		sAcc.withdraw(456.12);
		System.out.println("Balance: " + sAcc.getBalance());
		
		OverDraftAccount odAcc = new OverDraftAccount("OD1002", 20000.0, 10000.0);
		System.out.println("Over Draft Limit: " + odAcc.getOverDraftLimit());
		
		odAcc.withdraw(575.44);
		System.out.println("Balance: " + odAcc.getBalance());
		
		odAcc.withdraw(19804.12);
		System.out.println("Balance: " + odAcc.getBalance());
		
		SeniorCitizenSavingsAccount scAcc = new SeniorCitizenSavingsAccount("SC2382", 30000.0, 5.0, 2.0);
		scAcc.scInterest();
		System.out.println("Balance: " + scAcc.getBalance());
		
	}

}
