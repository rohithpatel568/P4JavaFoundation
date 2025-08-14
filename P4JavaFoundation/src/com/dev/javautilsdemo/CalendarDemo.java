package com.dev.javautilsdemo;

import java.util.Calendar;

public class CalendarDemo {

	public static void main(String[] args) {

		Calendar cal = Calendar.getInstance();
		
		System.out.println(cal.getTime());
		
		cal.set(2025, 12, 31);
		
		System.out.println(cal.getTime());
		
		System.out.println(cal.getTimeZone());

	}

}
