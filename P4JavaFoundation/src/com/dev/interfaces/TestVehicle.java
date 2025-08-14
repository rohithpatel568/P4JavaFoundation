package com.dev.interfaces;

public class TestVehicle {
	
	public static void main(String[] args) {
		
		Car car = new Car();
		car.insure();
		car.rent();
		
		Bike bike = new Bike();
		bike.insure();
		bike.rent();
		
		
	}

}
