package com.dev.inheritance.employeehierarchy;

public class Employee {
	
	private String name;
	private double salary;
	
	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}
	
	public String getName() {
		return name;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public double calculateBonus() {
		return salary * 0.5;
	}
	
	public void getDetails() {
		System.out.println("Name: " + name + "\nSalary: " + salary + "\nBonus: " + calculateBonus());
	}
	
}
