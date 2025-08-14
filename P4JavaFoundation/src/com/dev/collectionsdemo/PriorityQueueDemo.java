package com.dev.collectionsdemo;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {

		PriorityQueue<Integer> pq = new PriorityQueue<>();
		
		pq.add(12);
		pq.add(33);
		pq.add(4);
		pq.add(23);
		
		System.out.println(pq);

	}

}
