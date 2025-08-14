package com.dev.collectionsdemo;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {

		LinkedList<Integer> ll = new LinkedList<>();
		
		ll.add(4);
		ll.add(6);
		ll.add(1);
		
		System.out.println(ll);
		System.out.println(ll.size());
		
		ll.add(2, 7);
		System.out.println(ll);
		
		ll.addFirst(9);
		ll.addLast(8);
		
		System.out.println(ll);
		
		ll.removeFirst();
		
		Iterator<Integer> it = ll.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}

	}

}
