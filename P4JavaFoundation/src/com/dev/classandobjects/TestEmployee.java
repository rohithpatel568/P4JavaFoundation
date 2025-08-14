package com.dev.classandobjects;

public class TestEmployee {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp = new Employee();
		
		emp.empId = 222;
		emp.empName = "Stancy";
		emp.viewEmpDetails();
		
		Employee emp1 = new Employee();
		emp1.empId = 333;
		emp1.empName = "Jones";
		emp1.viewEmpDetails();
		
		Employee emp2 = new Employee(444);
		Employee emp3 = new Employee("Samarth");
		System.out.println(emp2.empId);
		System.out.println(emp3.empName);
		
		Employee emp4 = new Employee(666, "Rohith");
		emp4.viewEmpDetails();

	}

}
