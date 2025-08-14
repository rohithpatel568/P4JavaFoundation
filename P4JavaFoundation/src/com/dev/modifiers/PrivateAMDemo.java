package com.dev.modifiers;

public class PrivateAMDemo {
	
	private PrivateAMDemo() {
		System.out.println("PrivateAMDemo constructor");
	}
	
	private int var;
	
	private void method1() {
		System.out.println("Private method1");
	}
	
	public static void main(String[] args) {
		
		PrivateAMDemo obj = new PrivateAMDemo();
		
		System.out.println(obj.var);
		obj.method1();
		
	}
	

}
