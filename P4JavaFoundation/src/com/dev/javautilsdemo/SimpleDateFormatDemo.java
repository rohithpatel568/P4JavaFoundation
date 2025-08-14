package com.dev.javautilsdemo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormatDemo {

	public static void main(String[] args) {

		SimpleDateFormat sdfObj = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
		
		String formattedDate = sdfObj.format(new Date());
		
		System.out.println(formattedDate);

	}

}
