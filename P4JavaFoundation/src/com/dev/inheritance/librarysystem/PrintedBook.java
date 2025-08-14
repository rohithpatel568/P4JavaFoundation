package com.dev.inheritance.librarysystem;

public class PrintedBook extends Book {
	
	private int shelfLocation;

	public PrintedBook(String title, String author, String isbn, int shelfLocation) {
		super(title, author, isbn);
		this.shelfLocation = shelfLocation;
	}
	
	public void borrow() {
		displayInfo();
		System.out.println("Book at shelf location " + shelfLocation + " borrowed!");
	}

}
