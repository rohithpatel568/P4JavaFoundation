package com.dev.polymorphism;

import java.time.LocalDate;
import java.util.Objects;

public class Employee {

//	Fields and attributes
	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private final String companyName = "Deloitte";
	private int age;
	private LocalDate doj;
//	private double bonus;
	
	public Employee() {
		System.out.println("Default Constructor");
	} // Can also be a no-args constructor if we assign values in it as shown below
	
//	public Employee() {
//		empId = 111;
//	} // You can either have default constructor or no-args constructor but not both
	
	
//	Parameterized Constructor: A constructor with argument(s)
	
	public Employee(String empName) {
		this.empName = empName;
	}
	
	public Employee(int empId) {
		this.empId = empId;
	}
	
	public Employee(int empId, String empName, String designation, double salary, int age) {
		this.empId = empId;
		this.empName = empName;
		this.designation = designation;
		this.salary = salary;
		this.age = age >= 20 && age <= 60 ? age : 0;
	}
	
	public void viewDetails() {
		System.out.println("Employee ID: " + empId + "\nEmployee Name: " + empName + "\nSalary: " + salary + "\nAge: " + age + "\nCompany Name: " + companyName + "\nDesignation: " + designation + "\nDoJ: " + doj);
	}

	@Override
	public boolean equals(Object obj) {
		
		if(this == obj) return true;
		else if(obj == null) return false;
		else if(this.getClass() != obj.getClass()) return false;

		Employee other = (Employee) obj;
		
//		System.out.println(this.empName + " " + other.empName);
		
		return other.empId == this.empId;
	}

	@Override
	public String toString() {
		return empId + empName + designation + salary + age;
	}

	@Override
	public int hashCode() {

//		return Objects.hash(empId);
//		return Integer.parseInt(empName);
		return Objects.hash(empId, doj, empName);
		
	}

	

}

