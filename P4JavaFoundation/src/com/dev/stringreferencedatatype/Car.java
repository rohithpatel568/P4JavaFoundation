package com.dev.stringreferencedatatype;

public class Car {
	
	private String company;
	private String model;
	private double engineVersion;
	private String carType;
	
	public Car(String company) {
		this.company = company;
	}
	
	public Car(String company, String carType) {
		this(company);
		this.carType = carType;
	}
	
	public Car(double engineVersion, String carType) {
		this.engineVersion = engineVersion;
		this.carType = carType;
	}

	@Override
	public String toString() {
		return "Company: " + company + "\nModel: " + model + "\nEngine Version: " + engineVersion + "\nCar Type: " + carType;
	}
	
	

}
