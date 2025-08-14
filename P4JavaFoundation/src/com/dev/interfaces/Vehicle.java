package com.dev.interfaces;

public interface Vehicle {
	
	String brand = "BMW";
	int year = 2004;
	
	public default void rent() {
		System.out.println("Rented");
	}

}
