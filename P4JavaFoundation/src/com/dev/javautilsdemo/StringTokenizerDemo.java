package com.dev.javautilsdemo;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {

		String str = "Welcome to Deloitte!";
		StringTokenizer token = new StringTokenizer(str);
		System.out.println(token.countTokens());
		
		while(token.hasMoreElements()) {
			System.out.print(token.nextToken() + " ");
		}
		System.out.println();
		
		String str1 = "Hello,Welcome,World,Deloitte";
		StringTokenizer token1 = new StringTokenizer(str1, ",");
		System.out.println(token1.countTokens());
		
		while(token1.hasMoreElements()) {
			System.out.print(token1.nextElement() + " ");
		}
		System.out.println();
		
//		String str2 = "Welcome to Deloitte!";
		StringTokenizer token2 = new StringTokenizer(str1, "W", false);

		System.out.println(token2.countTokens());
		
		while(token2.hasMoreElements()) {
			System.out.print(token2.nextToken() + " ");
		}
		System.out.println();
		
		

	}

}
