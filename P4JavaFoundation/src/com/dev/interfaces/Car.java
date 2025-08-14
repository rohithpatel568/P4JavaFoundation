package com.dev.interfaces;

public class Car implements Insurable, Vehicle {

	@Override
	public void insure() {
		System.out.println("Insurance activated for Car");
	}

}
