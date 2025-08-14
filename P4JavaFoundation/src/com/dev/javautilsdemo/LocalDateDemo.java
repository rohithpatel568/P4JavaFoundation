package com.dev.javautilsdemo;

import java.time.LocalDate;
import java.time.LocalTime;

public class LocalDateDemo {

	public static void main(String[] args) {

		LocalDate now = LocalDate.now();
		
		System.out.println(now);

		System.out.println(now.getDayOfMonth());
		System.out.println(now.getDayOfYear());
		System.out.println(now.getDayOfWeek());
		System.out.println(now.getEra());
		
		System.out.println(now.plusDays(4));
		
		LocalDate of = LocalDate.of(2345, 2, 21);
		System.out.println(of.getDayOfWeek());

		LocalTime time = LocalTime.now();
		System.out.println(time);
		
		LocalTime ofTime = LocalTime.of(14, 45, 33);
		System.out.println(ofTime);
		System.out.println(ofTime.toNanoOfDay());
		System.out.println(ofTime.plusHours(-3));
		
	}

}
