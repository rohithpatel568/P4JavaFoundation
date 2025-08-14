package com.dev.inheritance.employeehierarchy;

public class Developer extends Employee{
	
	private String programmingLanguage;

	public Developer(String name, double salary, String programmingLanguage) {
		super(name, salary);
		this.programmingLanguage = programmingLanguage;
	}

	@Override
	public double calculateBonus() {
		return getSalary() * 0.7;
	}

//	@Override
//	public void getDetails() {
//		System.out.println("Name: " + getName() + "\nSalary: " + getSalary() + "\nBonus: " + calculateBonus());
//	}
	
	
}
