package com.cdac.main;

public class Test2 {
	
	// Method overloading with same name and different parameter list
	public static void PrintData(int val) {
		System.out.println("The val Is: "+ val );
	}
	public static void PrintData(String name) {
		System.out.println("The Name Is: "+ name );
	}
	public static void main(String[] args) {
		Test2.PrintData(17);
		Test2.PrintData("Shivam"); // early binding
	}
	
	public static <T> void PrintData(T name){
		
	}
	
	/* Polymorphism
	 * 		|--> CompileType:-> 
	 *		|-->RuntimeType :->
	 * */
}
