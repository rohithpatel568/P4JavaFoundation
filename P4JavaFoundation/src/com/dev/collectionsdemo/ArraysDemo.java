package com.dev.collectionsdemo;

import java.util.Arrays;

public class ArraysDemo {

	public static void main(String[] args) {
		
		int[] array = {2, 3, 6, 8, 0, 4};
		
		int[] array1 = {3, 4, 6, 3, 8, 0, 1};
		
		System.out.println(Arrays.equals(array, array1));
		
		Arrays.sort(array);
		
		for(int i : array) System.out.print(i + " ");
		
		int[] copyArray = Arrays.copyOf(array, array.length);
		
		System.out.println();
		
		for(int i: copyArray) System.out.print(i + " ");

	}

}
