package com.dev.stringreferencedatatype;

public class TestCar {

	public static void main(String[] args) {

		Car car1 = new Car("BMW");
		
		Car car2 = new Car("Audi", "Sports");
		
		Car car3 = new Car(12.38, "Sports");

		System.out.println(car1.toString());
		System.out.println("------------------------");
		
		System.out.println(car2.toString());
		System.out.println("------------------------");
		
		System.out.println(car3.toString());
		System.out.println("------------------------");

	}

}
