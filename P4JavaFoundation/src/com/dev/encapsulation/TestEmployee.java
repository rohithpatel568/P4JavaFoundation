package com.dev.encapsulation;

import java.time.LocalDate;

public class TestEmployee {

	public static void main(String[] args) {

		Employee1 emp = new Employee1(111, "Rohith", "Analyst", 760000.00, 21);
//		emp.setEmpName("Rohith");
//		emp.setEmpId(111);
//		emp.setSalary(760000.00);
//		emp.setDesignation("Analyst");
//		emp.setAge(21);
		emp.setSalary(emp.getSalary() + emp.getBonus());
		emp.setDoj(LocalDate.of(2025, 1, 23));
		emp.viewDetails();
//		System.out.println(emp.getBonus());
		
	}

}
