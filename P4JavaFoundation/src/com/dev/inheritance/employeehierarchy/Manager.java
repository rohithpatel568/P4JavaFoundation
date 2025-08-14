package com.dev.inheritance.employeehierarchy;

public class Manager extends Employee{
	
	private int teamSize;

	public Manager(String name, double salary, int teamSize) {
		super(name, salary);
		this.teamSize = teamSize;
	}

	@Override
	public double calculateBonus() {
		return getSalary() * 0.1;
	}

//	@Override
//	public void getDetails() {
//		System.out.println("Name: " + getName() + "\nSalary: " + getSalary() + "\nBonus: " + calculateBonus());
//	}
//	
	

}
