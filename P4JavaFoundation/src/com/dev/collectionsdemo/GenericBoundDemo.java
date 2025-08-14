package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Collection;

public class GenericBoundDemo {
	
//	? - unbound wild-card
//	it is used to accept any type of object
//	lower bound restriction : ? super Field (field represents super class)
//	upper bound restriction : ? extends Field (field represents sub class)
	
	public static void sample(Collection < ? super Integer> collection) {
		
//		parse all integer and number (Number is a super class to integer)
		
	}
	
	public static void sample1(Collection < ? extends Number> collection) {
		
//		loc
		
	}
	
	public static void sample2(Collection < ? extends Student> collection) {
		
//		loc
		
	}
	
	public static void sample3(Collection < ? super Student> collection) {
		
//		loc
		
	}

	public static void main(String[] args) {

		sample(new ArrayList<Integer>());
//		sample(new ArrayList<Double>());
//		sample(new ArrayList<String>());
		sample(new ArrayList<Number>());
		sample(new ArrayList<Object>());

		sample1(new ArrayList<Integer>());
		sample1(new ArrayList<Double>());
//		sample1(new ArrayList<String>());
		sample1(new ArrayList<Number>());
//		sample1(new ArrayList<Object>());
		sample1(new ArrayList<Byte>());
		
		sample2(new ArrayList<Student>());
		sample2(new ArrayList<Dept>());
//		sample2(new ArrayList<String>());
		
//		sample3(new ArrayList<Dept>());
		sample3(new ArrayList<Student>());

	}

}
