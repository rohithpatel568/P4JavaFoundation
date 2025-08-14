package com.dev.classandobjects;

public class Employee {

//	Attributes

	int empId;
	String empName;

//	Method

	public void viewEmpDetails() {
		System.out.println(empId + " - " + empName);
	}

//	Default Constructor
	public Employee() {

	}

	public int getEmpId() {
		return empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	// Parameterized 1
	public Employee(int empId) {
		this.empId = empId;
	}

	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}

	// Parameterized 2
	public Employee(String empName) {
		this.empName = empName;
	}

//	Main method

//	public static void main(String[] args) {
//		
//		Employee emp = new Employee(); // Employee() -> It is a constructor
//		emp.empId = 111;
//		emp.empName = "Kim Smith";
//		
////		System.out.println(emp.empId);
////		System.out.println(emp.empName);
//		
//		emp.viewEmpDetails();
//	}
}
