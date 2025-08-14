package com.dev.collectionsdemo;

import java.util.List;
import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {

		Stack<Integer> st = new Stack<>();
//		List<Integer> st = new Stack<>(); // upcasting
		
		st.add(4);
		
		st.push(4);
		st.push(0);
		st.push(7);
		
		System.out.println(st);

		st.pop();
		
		System.out.println(st);
		
		System.out.println(st.peek());
		
		System.out.println(st.empty());
		
		System.out.println(st.search(0));
		
		st.clear();
		System.out.println(st);

	}

}
