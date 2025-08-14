package com.dev.abstraction;

public abstract class Amazon {

	private double amazonDiscount;

	public Amazon() {
		amazonDiscount = 0.02;
	}

	public double getAmazonDiscount() {
		return amazonDiscount;
	}

	abstract void sellProduct(double price);

}

class AmazonSeller extends Amazon {

	private double sellerDiscount;

	public AmazonSeller(double sellerDisount) {
		this.sellerDiscount = sellerDisount;
	}

	@Override
	void sellProduct(double price) {
		double amount = price - (price * getAmazonDiscount() + sellerDiscount);
		System.out.println("Amount to be paid after applying discount: " + amount + "--->Normal");
	}

}

class AmazonPrimeSeller extends Amazon {

	private double sellerDiscount;
	private double primeDiscount;

	public AmazonPrimeSeller(double sellerDiscount, double primeDiscount) {
		this.primeDiscount = primeDiscount;
		this.sellerDiscount = sellerDiscount;
	}

	@Override
	void sellProduct(double price) {

		double amount = price - (price * getAmazonDiscount() + sellerDiscount + primeDiscount);
		System.out.println("Amount to be paid after applying discount: " + amount + "--->Prime");

	}

}