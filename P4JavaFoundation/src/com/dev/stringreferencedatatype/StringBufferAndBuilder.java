package com.dev.stringreferencedatatype;

public class StringBufferAndBuilder {
	
	

	public static void main(String[] args) {
		
		StringBuffer strBuf = new StringBuffer("Welcome");
		System.out.println(strBuf.append("Deloitte"));
		
		StringBuilder strBui = new StringBuilder("Welcome");
		System.out.println(strBui.append("Deloitte"));
		
//		String s = new String("Hello");
//		s.reverse(); // no reverse method
		
//		strBui.reverse();
		
		System.out.println(strBuf.reverse() + " | " + strBui);
		
		System.out.println(strBuf);

	}

}
