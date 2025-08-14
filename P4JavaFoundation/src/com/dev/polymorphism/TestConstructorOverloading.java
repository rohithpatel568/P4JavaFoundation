package com.dev.polymorphism;

public class TestConstructorOverloading {

	public static void main(String[] args) {

		Employee emp = new Employee();
		
//		emp.viewDetails();
		
		Employee emp1 = new Employee("Rohith");
		emp1.viewDetails();

	}

}
