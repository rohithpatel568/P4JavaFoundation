package com.dev.operators;

public class AssignmentOperator {

	public static void main(String[] args) {

//		Simple =
//		Compound -=, +=, *=, /=, %=
		
		int i = 5;
		
		i = i + 1;
		System.out.println(i);
		
		i += 2;
		System.out.println(i);

		i -= 1;
		System.out.println(i);
		
		i /= 2;
		System.out.println(i);
		
		i *= 3;
		System.out.println(i);
		
		i %= 5;
		System.out.println(i);
	}

}
