package com.dev.stringreferencedatatype;

public class StringDemo {

	public static void main(String[] args) {
		
		String str0 = "Welcome"; // literals
		System.out.println(str0);

		String str1 = new String(); // object creation
		str1 = "Hello";
		System.out.println(str1);

		String str2 = new String("Welcome to Deloitte.");
		System.out.println(str2);
		
		System.out.println(str2.charAt(11));
		System.out.println(str2.length() - str1.length());
		System.out.println(str2.compareTo(str1));
		
//		str0.concat(", " + str1); // nothing happens to str0 as it is immutable. but we can still reassign it to the str0 to make changes
		String temp = new String(str0.concat(", " + str1));
		System.out.println(temp);
		
		System.out.println(str2.substring(11));
		System.out.println(str2.substring(5, 15));
		System.out.println(str2.subSequence(5, 15));
		
		String str3 = "                        Deloitte                        ";
		System.out.println(str3.strip());
		System.out.println(str3.stripLeading());
		System.out.println(str3.stripTrailing());
		
		String str4 = "heLlo";
		System.out.println(str4.toUpperCase());
		System.out.println(str4.toLowerCase());
		System.out.println(str4.toUpperCase());
		
		System.out.println(str0 == str1);
		System.out.println(str0.equals(str1));
		System.out.println(str0.compareToIgnoreCase(str1));
		
		System.out.println(str1.replace("l", "ll"));
		
	}

}
