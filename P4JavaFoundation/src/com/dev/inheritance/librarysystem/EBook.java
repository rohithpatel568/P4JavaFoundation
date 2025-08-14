package com.dev.inheritance.librarysystem;

public class EBook extends Book {

	private double fileSize;
	
	public EBook(String title, String author, String isbn, double fileSize) {
		super(title, author, isbn);
		this.fileSize = fileSize;
	}
	
	public void download() {
		displayInfo();
		System.out.println("File Size: " + fileSize + "\nDownloading file...");
		System.out.println("File Downloaded!");
	}

}
