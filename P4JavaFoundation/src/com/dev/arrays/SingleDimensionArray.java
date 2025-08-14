package com.dev.arrays;

import java.util.Arrays;

public class SingleDimensionArray {

	public static void main(String[] args) {

//		dataType variableName = literals(values);
//		dataType variableName[] = new dataType[sizeOfArray];

		int arr[] = new int[4];

//		int i[] = {100, 200, 300};
//		int []i1 = {10, 20};
//		int[] i2 = {1};

//		Similar type of data

		arr[0] = 100;
		arr[1] = 200;
		arr[2] = 300;
		arr[3] = 400;
		// arr[4] = 500; // Array index out of bounds exception

		System.out.println(arr.length); // Size of the array

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

		String str[] = { "Smith", "Allen", "Jones", "Stancy", "Sarah" };
		System.out.print("\n");

		for (int i = 0; i < str.length; i++) {
			System.out.print(str[i] + " ");
		}

		System.out.print("\n");

		for (String s : str) { // Advanced for loop
			System.out.print(s + " ");
		}

		System.out.print("\n");

		Arrays.sort(str);
		for (String s : str) { // Advanced for loop
			System.out.print(s + " ");
		}
	}

}
