package com.dev.abstraction;

public class PartTime extends Employee {
	
	private double perHour;
	private double hours;
	
	public PartTime(double hours) {
		perHour = 150.0;
		this.hours = hours;
	}

	@Override
	public double calculateSalary() {
		return hours * perHour;
	}

}
