package com.cdac.main;

import java.util.HashMap;
import java.util.Map;


public class MapIntro {
	public static void main(String[] args) {
		HashMap<Integer,String> map = new HashMap<Integer,String>();

		map.put(1, "Shivam");
		map.put(2, "Rahul");
		map.put(3, "Amit");
		map.put(4, "Priya");
		map.put(5, "Sneha");
	
	//traversing on map by entrySet()
		System.out.println("Display of map using entrySet()");
	//Set<Entry<Integer, String>> entry = map.entrySet();
	for(Map.Entry<Integer, String> entry: map.entrySet()) {
		System.out.println(entry.getKey()+"--->"+entry.getValue());
	}
	
	
	 System.out.println();
	// traversing on map by keySet()
	for(Integer n :map.keySet()) {
		System.out.println(n+"--->"+map.get(n));
	}
	}

}
