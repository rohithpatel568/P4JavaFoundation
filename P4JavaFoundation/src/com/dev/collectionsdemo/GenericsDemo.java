package com.dev.collectionsdemo;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Supplier;
import com.dev.classandobjects.Employee;


class GenericClass<T> {
	
	public void display(T a, T b) {
		System.out.println("ab is: " + a + b);
	}
	
}

interface GenericInterface<T> {
	
	T concat(T a, T b);
//	String concat1(T a, T b);
	
}

class TestGenericInterface implements GenericInterface<Integer> {

	@Override
	public Integer concat(Integer a, Integer b) {
		return a + b;
	}
	
}

class TestGenericInterfaceString implements GenericInterface<String> {

	@Override
	public String concat(String a, String b) {
		return a + b;
	}
	
}

//class TestGenericInterfaceEmp implements GenericInterface<Employee> {
//
//	@Override
//	public String concat(Employee a, Employee b) {
//		return a.getEmpName() + " " + b.getEmpName();
//	}
//	
//}

public class GenericsDemo {

	public static void main(String[] args) {
		
		GenericClass<Integer> obj = new GenericClass<>();
		obj.display(5,  6);
		
		GenericClass<String> obj1 = new GenericClass<>();
		obj1.display("Hello", "World");
		
		TestGenericInterface obj2 = new TestGenericInterface();
		System.out.println(obj2.concat(1, 2));
		
		TestGenericInterfaceString obj3 = new TestGenericInterfaceString();
		System.out.println(obj3.concat("Tyler", "Durden"));
		
		Employee emp1 = new Employee(111, "Tyler");
		Employee emp2 = new Employee(222, "Durden");
		
//		TestGenericInterfaceEmp obj4 = new TestGenericInterfaceEmp();
		
//		System.out.println(obj4.concat1(emp1, emp2));

	}

}
