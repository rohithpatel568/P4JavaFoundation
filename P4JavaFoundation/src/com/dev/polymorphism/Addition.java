package com.dev.polymorphism;

public class Addition {
	
	public int add(int a, int b) {
		return a + b;
	}
	
	public int add(int a, int b, int c) {
		return a + b + c;
	}
	
	public String add(String str, int a) {
		return str + a;
	}
	
	public float add(int a, float b) {
		return a + b;
	}
	
	public double add(double a, double b) {
		return a + b;
	}

	public static void main(String[] args) {
		
		Addition obj = new Addition();

		System.out.println(obj.add(1, 2));
		System.out.println(obj.add(1, 2, 3));
		System.out.println(obj.add("Hello", 3));
		System.out.println(obj.add(5,  5.3));
		System.out.println(obj.add(10.2, 13.3));
		
	}

}
