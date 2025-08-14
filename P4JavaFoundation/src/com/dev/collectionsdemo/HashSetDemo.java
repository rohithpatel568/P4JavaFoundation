package com.dev.collectionsdemo;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {

		HashSet<Integer> hs = new HashSet<>();
		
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
