package com.dev.collectionsdemo;

//import java.util.HashMap;
import java.util.LinkedHashMap;
//import java.util.Hashtable;
import java.util.Map.Entry;

//import com.sun.tools.classfile.CharacterRangeTable_attribute.Entry;

public class LinkedHashMapDemo {

	public static void main(String[] args) {

		LinkedHashMap<String, Integer> marks = new LinkedHashMap<>();
		marks.put("Tyler", 36);
		marks.put("Tony", 99);
		marks.put("Peter", 89);
		marks.put("Banner", 95);

		System.out.println(marks);
		
		for(Entry<String, Integer> it : marks.entrySet()) {
			System.out.println(it.getKey() + " - " + it.getValue());
		}
		
	}

}
