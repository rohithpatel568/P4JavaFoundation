package com.dev.collectionsdemo;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {

		Vector<Integer> vec = new Vector<>();
		
		vec.add(13);
		vec.add(55);
		vec.add(23);
		
		vec.addFirst(33);
		
		System.out.println(vec + " ---> Size: " + vec.size());

	}

}
