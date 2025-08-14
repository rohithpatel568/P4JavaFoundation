package com.dev.inheritance;

// Parent Class
// ClassA is a parent to ClassB
class ClassA {

	public ClassA() {
		System.out.println("Default constructor of ClassA");
	}
	
	public ClassA(int i) {
		this.i = i;
		System.out.println("Parameterized constructor of ClassA");
	}
	
	int i = 20;

	public void parentMethod() {
		System.out.println("Class A - Parent Method");
	}

}

// Child Class
// is-a relationship : extends
// ClassB is a child to ClassA
class ClassB extends ClassA {
	
	public ClassB() {
		super(); // Class the constructor of parent class
		System.out.println("Default constructor of ClassB");
	}
	
	public ClassB(int j) {
//		super(19);
		this.j = j;
		System.out.println("Parameterized constructor of ClassB");
	}

	int j = 10;
	
	public void childMethod() {
		parentMethod();
		System.out.println("Class B - Child Method");
	}
	
	public int add() {
		return i + j;
	}

}

public class SimpleInheritance {

	public static void main(String[] args) {

//		obj has-a relationship with ClassA
		ClassA obj = new ClassA();
		obj.parentMethod();
		
		System.out.println("----------------------------------");

		ClassB objB = new ClassB();
		objB.childMethod();
		objB.parentMethod();
		System.out.println(objB.add());
//		objB.toString(); -->toString is coming from the Object class (Super Class)
		
		ClassB objB1 = new ClassB(10);
		objB1.parentMethod();
		
		System.out.println("-----------------------------------");
		
		ClassA obj1 = new ClassB();
		obj1.parentMethod();

	}

}
