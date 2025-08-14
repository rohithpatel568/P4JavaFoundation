package com.dev.polymorphism;

import com.dev.encapsulation.Employee1;

public class TestEmployee {

	@SuppressWarnings("unlikely-arg-type")
	public static void main(String[] args) {

		Employee emp = new Employee();
//		Employee emp1 = new Employee(987347);
		
		
		Employee1 emp2 = new Employee1();
		
		System.out.println(emp.toString());
		System.out.println(emp2.toString());
		
		System.out.println(emp.equals(emp2));
		
		System.out.println(emp.hashCode()); // numerical representation of an object in integer format
		
		System.out.println(emp2.hashCode());

	}

}
