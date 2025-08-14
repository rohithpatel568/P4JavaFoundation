package com.dev.stringreferencedatatype;

public class UniversityEnrollmentSystem {
	
	private String stuName;
	private int stuId;
	private String courseName;
	
	public UniversityEnrollmentSystem(String stuName, int stuId, String courseName) {
		this.stuName = stuName;
		this.stuId = stuId;
		this.courseName = courseName;
	}
	
	public void getDetails() {
		System.out.println("Student Name: " + stuName + "\nStudent ID: " + stuId + "\nCourse Name: " + courseName);
	}
	
	
	

	@Override
	public int hashCode() {
		return this.stuId;
	}

	public static void main(String[] args) {
		
		UniversityEnrollmentSystem obj = new UniversityEnrollmentSystem("Steve", 1244, "CSE");
		
		obj.getDetails();
		
		System.out.println("Student ID is: " + obj.hashCode());

	}

}
