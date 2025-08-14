package com.dev.collectionsdemo;

//import java.util.HashMap;
//import java.util.LinkedHashMap;
//import java.util.Hashtable;
import java.util.Map.Entry;
import java.util.TreeMap;

//import com.sun.tools.classfile.CharacterRangeTable_attribute.Entry;

public class TreeMapDemo {

	public static void main(String[] args) {

		TreeMap<String, Integer> marks = new TreeMap<>();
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
