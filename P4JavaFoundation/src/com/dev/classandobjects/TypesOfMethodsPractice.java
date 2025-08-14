package com.dev.classandobjects;

public class TypesOfMethodsPractice {
	
//	Method with args and return type
	public int meth1(int x, int y) {
		System.out.print("Method with args and return type ");
		return x + y;
	}
	
//	Method with args and no return type
	public void meth2(int x, int y) {
		System.out.print("Method with args and no return type ");
		System.out.println("X + Y: " + x + y);
	}
	
//	Method with no args and return type
	public int meth3() {
		System.out.print("Method with args and no return type ");
		return 4;
	}
	
//	Method with no args and no return type
	public void meth4() {
		System.out.print("Method with args and no return type ");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TypesOfMethodsPractice obj = new TypesOfMethodsPractice();
		System.out.print(obj.meth1(3, 5) + "\n");
		obj.meth2(4, 50);
		System.out.print(obj.meth3() + "\n");
		obj.meth4();
	}

}
