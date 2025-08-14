package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsClassDemo {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		
		al.add(12);
		al.add(15);
		al.add(4);
		al.add(398);
		al.add(43);
		al.add(322);
		
		System.out.println(al);
		
		Collections.shuffle(al);
		System.out.println(al);
		
		Collections.sort(al);
		System.out.println(al);
	
		Collections.fill(al, 1);
		System.out.println(al);

	}

}
