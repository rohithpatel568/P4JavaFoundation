package com.dev.operators;

public class BitwiseOperators {

	public static void main(String[] args) {

//		Bitwise Operators: &, |, ^, ~, >>, <<
		
		int a = 10; // 1010
		int b = 15; // 1111
		
		System.out.println(a & b); // bitwise and
		
		System.out.println(a | b); // bitwise or
		
		System.out.println(~a); // bitwise not
		System.out.println(~b); // bitwise not
		
		System.out.println(a ^ b); // bitwise xor
		
		System.out.println(a << 2); // left shift
		System.out.println(b >> 2); // right shift
		
		int c = -10;
		System.out.println(c >>> 2); // unsigned right shift | There's no unsigned left shift

	}

}
