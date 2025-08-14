package com.dev.collectionsdemo;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) {

		LinkedHashSet<Integer> hs = new LinkedHashSet<>();
		
		hs.add(23);
		hs.add(22);
		hs.add(22);
		hs.add(43);
		hs.add(43);
		
		System.out.println(hs);
		
		hs.add(283);
		hs.add(383);
		hs.add(873);
		hs.add(545);
		hs.add(873);

		Iterator<Integer> it = hs.iterator();
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		
		System.out.println();
		
		it = hs.iterator();
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		
		System.out.print("\n");
		
		System.out.println(hs);

	}

}
