package com.dev.inheritance.librarysystem;

public class Task {

	public static void main(String[] args) {

		Book book = new Book("Think Like a Monk", "Jay Shetty", "ISB7563384");
		book.displayInfo();
		
		System.out.println("-------------------------");
		
		EBook eBook = new EBook("The Monk Who Sold His Ferrari", "Robin Sharma", "ISB9856339", 45.67);
		eBook.download();
		
		System.out.println("-------------------------");
		
		PrintedBook pBook = new PrintedBook("How to Disappear", "Gillian McAllister", "ISB9348735", 345);
		pBook.borrow();
		
		System.out.println("-------------------------");

	}

}
