package com.dev.stringreferencedatatype;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;

public class Program1 {

	public static void main(String[] args) {

		String str = new String("I can can I do this Do do this do do this this yes");
		
		String[] arr;
		arr = str.split(" ");

		ArrayList<String> ans = new ArrayList<>();
		for(int i = 0; i < arr.length; i++) {
			boolean flag = false;
			for(int j = 0; j < arr.length; j++) {
				if(i != j && arr[i].equalsIgnoreCase(arr[j])) {
					flag = true;
					break;
				}
			}
			if(flag == false) ans.add(arr[i]);
		}
		
//		System.out.println(str);
		str = "";
		for(String s : ans) str += s + " ";
		
		System.out.println(str);
	}

}
