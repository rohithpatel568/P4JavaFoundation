package com.dev.modifiers;

public class NestedClassDemo {
	
	String msg = "I am nested class demo";
	
	public class InnerClass {
		
		public void print() {
			System.out.println("I am inner class method");
			System.out.println("The nested class message is: " + msg);
		}
		
	}
	
	public static class  StaticInnerClass {
		
		public void print() {
			System.out.println("I am static inner class method");
//			System.out.println("The nested class message is: " + msg);
		}
		
	}

	public static void main(String[] args) {

		NestedClassDemo outer = new NestedClassDemo();
		System.out.println("From the main method: " + outer.msg);

		NestedClassDemo.InnerClass obj = outer.new InnerClass();
		obj.print();
		
		NestedClassDemo.StaticInnerClass obj1 = new NestedClassDemo.StaticInnerClass();
		obj1.print();
		
		StaticInnerClass obj2 = new StaticInnerClass();
		obj2.print();

	}

}
