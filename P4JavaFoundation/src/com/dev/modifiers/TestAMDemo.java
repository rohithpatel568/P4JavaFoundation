package com.dev.modifiers;

public class TestAMDemo {

	public static void main(String[] args) {

		Demo obj = new Demo();
		
		System.out.println(obj.var);
		
		obj.method1();
		Demo.method2();
		
		ProtectedAMDemo obj1 = new ProtectedAMDemo();
		
		System.out.println(obj1.var);
		obj1.method1();

	}

}
