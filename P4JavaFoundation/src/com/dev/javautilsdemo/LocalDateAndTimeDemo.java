package com.dev.javautilsdemo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateAndTimeDemo {

	public static void main(String[] args) {

		LocalDateTime obj = LocalDateTime.now();

		System.out.println(obj);

		System.out.println(LocalDateTime.of(2023, 1, 1, 1, 1, 1));
		
		System.out.println(obj.plusDays(4));
		System.out.println(obj.plusHours(3));
		
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		String formatted = obj.format(format);
		System.out.println(formatted);

	}

}
