package com.dev.arrays;

public class TwoDimensionalArrays {

	public static void main(String[] args) {

		int intArr[][] = new int[3][2];

		intArr[0][0] = 100;
		intArr[0][1] = 200;
		intArr[1][0] = 300;
		intArr[1][1] = 400;
		intArr[2][0] = 500;
		intArr[2][1] = 600;
		
//		intArr.length --> Return the number of rows
		
		for(int i = 0; i < intArr.length; i++) {
			for(int j = 0; j < intArr[i].length; j++) {
				System.out.print(intArr[i][j] + " ");
			}
			System.out.println();
		}

//		2D array for category-item
		
		String catItem[][] = new String[3][2];

		catItem[0][0] = "Book";
		catItem[0][1] = "Think Like a Monk";
		catItem[1][0] = "Electronics";
		catItem[1][1] = "Google Pixel 9Pro";
		catItem[2][0] = "Shoes";
		catItem[2][1] = "Converse Chuck Tailor";
		
		for(int i = 0; i < catItem.length; i++) {
			for(int j = 0; j < catItem[i].length; j++) {
				System.out.print(catItem[i][j] + "|");
			}
			System.out.println();
		}
		
		Object objArr[][] = new Object[5][1];

		objArr[0][0] = "Kim Smith";
		objArr[1][0] = 111;
		objArr[2][0] = 333.54;
		objArr[3][0] = 'M';
		objArr[4][0] = true;
	}

}
