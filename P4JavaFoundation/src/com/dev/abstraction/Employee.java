package com.dev.abstraction;

public abstract class Employee {
	
	public Employee() {
		System.out.println("Constructor of employee class");
	}
	
	public abstract double calculateSalary();
	
	public void downloadPaySlip() {
		System.out.println("Payslip downloaded!");
	}

}
