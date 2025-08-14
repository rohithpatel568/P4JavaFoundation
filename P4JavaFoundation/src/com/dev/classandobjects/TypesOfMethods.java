package com.dev.classandobjects;

public class TypesOfMethods {

//	Static Method

//	A method with argument and return type
	public static int method1(int x, int y) {
		return x + y;
	}

//	A method with argument and no return type
	public static void method3(int x, int y) {
		int temp = x;
		x = y;
		y = temp;
	}

//	A method without argument and no return type
	public static void method2() {
		return;
	}

//	A method without argument and return type
	public static int method4() {
		return 5;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
