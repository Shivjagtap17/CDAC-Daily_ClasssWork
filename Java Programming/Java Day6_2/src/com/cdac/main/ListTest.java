package com.cdac.main;

import java.util.ArrayList;

public class ListTest {
	public static void main(String[] args) {
		ArrayList list1 = new ArrayList(); // Raw list
		
		// add objects in list
		list1.add("Malkeet");
		list1.add(100);
		list1.add(234.45f);
		list1.add(true);
		
		System.out.println("List contain:"+list1);
		for(Object o : list1) {
			System.out.println(o);
		}
		list1.add(65);
		
		//list1.removeLast();
		
		
		
	}

}
