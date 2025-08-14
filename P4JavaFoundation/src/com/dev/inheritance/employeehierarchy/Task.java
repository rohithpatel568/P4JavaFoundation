package com.dev.inheritance.employeehierarchy;

public class Task {

	public static void main(String[] args) {

		Employee emp = new Employee("Tyler Durden", 1000000);
		emp.calculateBonus();
		emp.getDetails();
		
		System.out.println("-------------------------");
		
		Manager mgr = new Manager("Walter", 2000000, 6);
		mgr.calculateBonus();
		mgr.getDetails();
		
		System.out.println("-------------------------");
		
		Developer dlp = new Developer("Jesse", 1500000, "Java");
		dlp.calculateBonus();
		dlp.getDetails();

	}

}
