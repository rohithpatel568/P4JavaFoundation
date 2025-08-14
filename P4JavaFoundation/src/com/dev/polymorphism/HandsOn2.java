package com.dev.polymorphism;

public class HandsOn2 {
	
	String name, major;
	int age;
	
	public HandsOn2() {
		System.out.println("Student record created");
	}
	
	public HandsOn2(String name) {
		System.out.println("Student record created");
		this.name = name;
	}
	
	public HandsOn2(String name, int age) {
		this(name);
		this.age = age;
	}
	
	public HandsOn2(String name, int age, String major) {
		this(name, age);
		this.major = major;
	}
	
	public void viewDetails() {
		System.out.println("Name: " + name + "\nAge: " + age + "\nMajor: " + major);
	}

	public static void main(String[] args) {
		
		HandsOn2 stu = new HandsOn2();
		stu.viewDetails();
		
		HandsOn2 stu1 = new HandsOn2("Temp Name 1");
		stu1.viewDetails();
		
		HandsOn2 stu2 = new HandsOn2("Temp Name 2", 18);
		stu2.viewDetails();
		
		HandsOn2 stu3 = new HandsOn2("Temp Name 3", 17, "CSE");
		stu3.viewDetails();

	}

}
