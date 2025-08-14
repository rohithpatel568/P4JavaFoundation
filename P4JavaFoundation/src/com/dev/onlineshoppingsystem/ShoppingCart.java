package com.dev.onlineshoppingsystem;

import java.util.ArrayList;

public class ShoppingCart {

//	Attributes
	
	ArrayList<String> items = new ArrayList<>();
	
//	Methods
	
	public void addItem(String item) {
		
		System.out.println("Item added!");
		
	}
	
	public void remove(String item) {
		
		System.out.println("Item removed!");
		
	}
}
