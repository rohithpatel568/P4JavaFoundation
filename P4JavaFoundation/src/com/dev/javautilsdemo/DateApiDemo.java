package com.dev.javautilsdemo;

import java.util.Date;

//import java.sql.Date;

public class DateApiDemo {

	public static void main(String[] args) {
		
		Date now = new Date();
		System.out.println(now);
		
		Date specificDate = new Date(98634982949L);
		System.out.println(specificDate);
		
		System.out.println(now.getDay());
		System.out.println(now.getDate());
		System.out.println(now.getHours());
		System.out.println(now.getMinutes());
		System.out.println(now.getSeconds());
		System.out.println(now.getMonth());
		System.out.println(now.getTime());

		System.out.println(now.after(specificDate));
		System.out.println(now.before(specificDate));

	}

}
