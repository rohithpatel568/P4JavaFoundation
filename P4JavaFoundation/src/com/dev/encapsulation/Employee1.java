package com.dev.encapsulation;

import java.time.LocalDate;

public class Employee1 {

//	Fields and attributes
	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private final String companyName = "Deloitte";
	private int age;
	private LocalDate doj;
//	private double bonus;
	
	public Employee1() {
		
	}
	
	public Employee1(int empId, String empName, String designation, double salary, int age) {
		this.empId = empId;
		this.empName = empName;
		this.designation = designation;
		this.salary = salary;
		this.age = age >= 20 && age <= 60 ? age : 0;
	}

//	getter and setter methods
	
	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void setAge(int age) {
		if(age >= 20 && age <= 60) this.age = age;
		else System.out.println("Incorrect age entered");
	}
	
	public int getAge() {
		return age;
	}
	
	public LocalDate getDoj() {
		return doj;
	}

	public void setDoj(LocalDate doj) {
		this.doj = doj;
	}

	public double getBonus() {
//		return this.salary * 0.02;
		return salary < 500000 ? this.salary * 0.02 : salary >= 500000 && salary < 800000 ? this.salary * 0.05 : this.salary * 0.06;
	}
	
	public void viewDetails() {
		System.out.println("Employee ID: " + empId + "\nEmployee Name: " + empName + "\nSalary: " + salary + "\nAge: " + age + "\nCompany Name: " + companyName + "\nDesignation: " + designation + "\nDoJ: " + doj);
	}


}
