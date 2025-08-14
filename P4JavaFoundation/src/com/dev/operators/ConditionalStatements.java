package com.dev.operators;

public class ConditionalStatements {

	public static void main(String[] args) {

		int a = 10, b = 20, c = 30;
		
//		if, if-else, if-else ladder, nested if
		
//		simple if
		if(a == 10) System.out.println("Simple yes");
		
//		if-else
		if(a < b) System.out.println("a is less than b");
		else System.out.println("b is less than a");
		
//		if-else ladder
		if(a > b && a > c) System.out.println("a is greater than b and c");
		else if(b > a && b > c) System.out.println("b is greater than a and c");
		else System.out.println("c is greater than a and b");
		
		System.out.println(a > b && a > c ? "a is greater than b and c" : b > a && b > c ? "b is greater than a and c" : "c is greater than a and b");
		
//		nested if
		if(a >= 10) {
			System.out.println("a is greater than equal to 10");
			if(a == 10) System.out.println("a is equal to 10");
		}
		
//		switch
		switch(a) {
		case 10: System.out.println("a is equal to 10");
				 break;
		case 20: System.out.println("a is equal to 20");
				 break;
		default: System.out.println("a is neither equal to 10 nor 20");
		}
		
		a += 1;
		
//		Ternary operator
		System.out.println(a != 10 ? "a is not equal to 10" : "a is equal to 10");

	}

}
