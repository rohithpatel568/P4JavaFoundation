package com.dev.polymorphism;

public class ThisMethod {
	
	int val1, val2, val3;
	
	public ThisMethod(int v1) {
		this.val1 = v1;
		System.out.println("Single arg constructor for val1");
	}
	
	public ThisMethod(int v1, int v2) {
		this(v1);
		this.val2 = v2;
		System.out.println("Two args constructor for val1 and val2 using constructor chaining");
	}
	
	public ThisMethod(int v1, int v2, int v3) {
		this(v1, v2);
		this.val3 = v3;
		System.out.println("Three args constructor for val1, val2, and val3 using constructor chaining");
	}
	
	void display() {
		System.out.println("Welcome to Deloitte");
	}
	
	void invoke() {
		this.display();
		method1();
	}
	
	static void method1() {
		System.out.println("This is a static method");
	}

	public static void main(String[] args) {

		ThisMethod obj = new ThisMethod(1, 2, 3);
		
		obj.invoke();

	}

}
