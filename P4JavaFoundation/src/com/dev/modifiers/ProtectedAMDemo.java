package com.dev.modifiers;

public class ProtectedAMDemo {
	
	protected ProtectedAMDemo() {
		System.out.println("ProtectedAMDemo constructor");
	}
	
	protected int var;
	
	protected void method1() {
		System.out.println("ProtectedAMDemo method1");
	}

	public static void main(String[] args) {
		
		ProtectedAMDemo obj = new ProtectedAMDemo();
		
		System.out.println(obj.var);
		obj.method1();

	}

}
