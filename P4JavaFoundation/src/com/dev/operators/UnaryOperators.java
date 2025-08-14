package com.dev.operators;

public class UnaryOperators {

	public static void main(String[] args) {
		
//		Unary operators: -, !, ++, --
		
		int a = 10;
		System.out.println(-a);
		
		System.out.println(a++);
		System.out.println(++a);
		
		System.out.println(a--);
		System.out.println(--a);
		
		int x = 10;
		int res = --x + x-- - x + --x;
		System.out.println(res);
		System.out.println(x);
		
		int res1 = x++ + -x++ -x--; // 7 + -8 - 9 => -10 | x = 8;
		System.out.println(res1);
		System.out.println(x);

	}

}
