package com.dev.abstraction;

public class TestAmazonDiscount {

	public static void main(String[] args) {

//		Amazon obj = new Amazon();
		AmazonSeller amzSeller = new AmazonSeller(0.05);
		amzSeller.sellProduct(456);
		
		AmazonPrimeSeller amzPrimeSeller = new AmazonPrimeSeller(0.05, 0.60);
		amzPrimeSeller.sellProduct(456);

	}

}
