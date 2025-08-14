package com.dev.inheritance.librarysystem;

public class Book {
	
	private String title, author, isbn;
	
	public Book(String title, String author, String isbn) {
		super();
		this.title = title;
		this.author = author;
		this.isbn = isbn;
	}


	public void displayInfo() {
		System.out.println("Title: " + title + "\nAuthor: " + author + "\nISBN: " + isbn);
	}

}
