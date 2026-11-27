package com.cdac.main.classwork;

public class StaticDemo {
	
	static int number ;
	static {
		number = 100;
		System.out.println("in static block ");
		
	}
	public static void main(String[] args) {
	
		System.out.println("in main");
		//StaticDemo d1 = new StaticDemo();
	}

}
