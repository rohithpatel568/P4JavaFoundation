package com.dev.collectionsdemo;

import com.dev.classandobjects.Employee;

class Container<T> {
	
	T var;
	
	public void display() {
		System.out.println(var);
	}
	
	public T getVar() {
		return var;
	}
	
	public void setVar(T var) {
		this.var = var;
	}
	
}

class ContainerNumber<T extends Number> {
	
T var;
	
	public void display() {
		System.out.println(var);
	}
	
	public T getVar() {
		return var;
	}
	
	public void setVar(T var) {
		this.var = var;
	}
	
}

public class GenericsDemo1 {
	
	public static void main(String[] args) {
		
		Container<Integer> obj = new Container<>();
		obj.setVar(5);
		obj.display();
		
		Container<String> obj1 = new Container<>();
		obj1.setVar("Hello");
		obj1.display();
		
		Container<Double> obj2 = new Container<>();
		obj2.setVar(394.34);
		obj2.display();
		
		Employee emp = new Employee(111, "Tyler");
		Container<Employee> obj3 = new Container<>();
		obj3.setVar(emp);
		obj3.getVar().viewEmpDetails();

		ContainerNumber<Integer> obj4 = new ContainerNumber<>();
		obj4.setVar(98734);
		obj4.display();

		ContainerNumber<Double> obj5 = new ContainerNumber<>();
		obj5.setVar(9937.33);
		obj5.display();
	}
	
}
