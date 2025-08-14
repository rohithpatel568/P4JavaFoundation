package com.dev.operators;

public class LoopingStructure {

	public static void main(String[] args) {
		
//		for loop
//		Initialization, Condition, Increment/Decrement
		for(int i = 0; i < 10; i++) {
			System.out.println(i);
		}
		System.out.println("-------------------------");

//		while loop
		int flag = 0;
		while(flag < 10) {
			System.out.println(flag++);
		}
		System.out.println("-------------------------");
		
//		do-while loop
		flag = 0;
		do {
			System.out.println(flag++);
		} while(flag < 10);
		System.out.println("-------------------------");
		
	}

}
