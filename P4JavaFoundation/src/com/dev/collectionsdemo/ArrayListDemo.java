package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();
		
		al.add(12);
		al.add(15);
		al.add(4);
		
//		al.r
		
		System.out.println(al.size());
		
		System.out.println(al.indexOf(4));
		
//		System.out.println(al.isEmpty());
		
		ArrayList<Integer> all = new ArrayList<>();
		
		all.add(45);
		all.add(18);
		all.add(7);
		
		al.addAll(all);
		
		System.out.println(al.size());
		
		System.out.println(al);
		
		System.out.println(all.contains(18));
		
		al.sort(null);
		
		System.out.println(al);
		
		System.out.println("\n---------------------------------\n");
		
		ArrayList<String> stringAL = new ArrayList<>();
		
		stringAL.add("Tyler");
		stringAL.add("Tony");
		stringAL.add("Peter");
		
		System.out.println(stringAL + " --> Size: " + stringAL.size());
		
		Iterator<String> it = stringAL.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		
		System.out.println();

		for(Iterator<String> it1 = stringAL.iterator(); it1.hasNext(); ) {
			System.out.print(it1.next() + " ");
		}
		
		
	}

}
