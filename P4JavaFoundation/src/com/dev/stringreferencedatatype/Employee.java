package com.dev.stringreferencedatatype;

public class Employee {
	
//	instance variables
	private int empId;
	private String empName;
	private final String companyName = "Deloitte";
	private int age;
	private double yearsOfExperience;
	
//	static variable
	private static double baseSalary = 5.5;
	
//	non-static method
	public double getSalary() {
		double mulConst = 1.5;
		
		return (baseSalary + mulConst * yearsOfExperience);
	}
	
//	non-static method
	public void getDetails() {
		System.out.println("Employee ID: " + empId + "\nEmployee Name: " + empName + "\nCompany Name: " + companyName);
	}

	public static void main(String[] args) {

//		local variables
		int num1 = 10;
		int num2 = 20;
		
//		Reference variable
		Employee emp;
		
//		Object creation
		Employee emp1 = new Employee();
		emp1.empId = 123;
		emp1.empName = "Smith";
		emp1.getDetails();
		
		Employee emp2 = new Employee();
		System.out.println(emp2.getSalary());

	}

}
