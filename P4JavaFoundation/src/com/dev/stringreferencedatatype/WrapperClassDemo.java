package com.dev.stringreferencedatatype;

public class WrapperClassDemo {

	public static void main(String[] args) /*throws InterruptedException*/ {
		
		int i = 11; // i is a variable

		Integer i2 = new Integer(i); // i2 is an object - Auto boxing
		
		String str = new String(i2.toString());
		System.out.println(str);

		int i3 = i2; // unboxing
		System.out.println(i3);
		
		int i4 = Integer.parseInt("123");
		System.out.println(i4);
		
		// Thread.sleep(20000); // compile time exception

	}

}
