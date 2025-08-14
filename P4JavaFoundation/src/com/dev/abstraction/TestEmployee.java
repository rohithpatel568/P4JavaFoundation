package com.dev.abstraction;

public class TestEmployee {

	public static void main(String[] args) {

//		Employee emp = new Employee();
//		emp.downloadPaySlip();
		
		PartTime pt = new PartTime(5.0);
		System.out.println("Salary: " + pt.calculateSalary());
		pt.downloadPaySlip();
		
		FullTime ft = new FullTime();
		System.out.println("Salary: " + ft.calculateSalary());
		ft.downloadPaySlip();

	}

}
