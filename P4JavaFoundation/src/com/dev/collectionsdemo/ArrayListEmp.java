package com.dev.collectionsdemo;

import com.dev.classandobjects.Employee;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class ArrayListEmp {

	public static void main(String[] args) {


		ArrayList arrList = new ArrayList();

		arrList.add(12);
		arrList.add("Tyler");
		arrList.add(true);
		arrList.add('R');
		arrList.add(23.242);

		System.out.print(arrList);
		System.out.println();

		ArrayList<Employee> arrEmp = new ArrayList<>();

		Employee emp1 = new Employee(123, "Tyler");
		Employee emp2 = new Employee(234, "Peter");
		Employee emp3 = new Employee(453, "Tony");
		Employee emp4 = new Employee(123, "Tyler Durden");

		arrEmp.add(emp1);
		arrEmp.add(emp2);
		arrEmp.add(emp3);
		arrEmp.add(emp4);

		Iterator<Employee> it = arrEmp.iterator();

		while (it.hasNext()) {
			it.next().viewEmpDetails();
		}
		
		System.out.println("\n");

		Comparator<Employee> comp = new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				if (o1.getEmpName().equals(o2.getEmpName()))
					return 0;
				else if(o1.getEmpName().length() > o1.getEmpName().length()) return -1;
				else return 1;
			}

		};

		Collections.sort(arrEmp, comp);
		it = arrEmp.iterator();

		while (it.hasNext()) {
			it.next().viewEmpDetails();
		}
//		System.out.print(arrEmp);

	}

}
