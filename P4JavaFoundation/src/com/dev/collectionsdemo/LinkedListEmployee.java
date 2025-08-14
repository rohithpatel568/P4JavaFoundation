package com.dev.collectionsdemo;
import java.util.Iterator;
import java.util.LinkedList;

import com.dev.classandobjects.Employee;

public class LinkedListEmployee {

	public static void main(String[] args) {
		
		LinkedList<Employee> empLL = new LinkedList<>();
		
		Employee emp1 = new Employee(123, "Tyler");
		Employee emp2 = new Employee(234, "Peter");
		Employee emp3 = new Employee(432, "Tony");
		
		empLL.add(emp1);
		empLL.add(emp2);
		empLL.add(emp3);
		
		Iterator<Employee> it = empLL.iterator();
		while(it.hasNext()) {
			it.next().viewEmpDetails();
		}

	}

}
