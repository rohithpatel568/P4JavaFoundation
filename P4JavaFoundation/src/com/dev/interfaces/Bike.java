package com.dev.interfaces;

public class Bike implements Insurable, Vehicle {

	@Override
	public void insure() {
		System.out.println("Insurance applied on Bike");
	}

}
