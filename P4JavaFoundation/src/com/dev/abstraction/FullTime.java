package com.dev.abstraction;

public class FullTime extends Employee{
	
	private double salary;
	
	public FullTime() {
		salary = 98000.50;
	}

	@Override
	public double calculateSalary() {
		return salary;
	}

}
