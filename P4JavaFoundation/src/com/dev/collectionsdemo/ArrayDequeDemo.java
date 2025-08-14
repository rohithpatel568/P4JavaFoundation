package com.dev.collectionsdemo;

import java.util.ArrayDeque;
import java.util.Iterator;

public class ArrayDequeDemo {

	public static void main(String[] args) {
		
		ArrayDeque<Integer> aq = new ArrayDeque<>();
		
		aq.add(34);
		aq.add(22);
		aq.add(98);
		
		System.out.println(aq);
		
		aq.remove();
		System.out.println(aq);
		
		aq.addFirst(21);
		
		System.out.println(aq);
		
		Iterator<Integer> it = aq.iterator();
		while(it.hasNext()) System.out.print(it.next() + " ");

	}

}
