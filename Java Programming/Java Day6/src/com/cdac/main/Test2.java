package com.cdac.main;
/*
 Exception Chaining:
 Use case: banking system for password authentication/ pass validation
 
 */
public class Test2 {
	
	public static void ExtractInt(String str) 
	{	
		int num = Integer.parseInt(str); 
		System.out.println("Number: "+num);
		
	}
	public static void Division(int a, int b) 
	{	
		int res = a/b;  
		System.out.println("Result: "+res);
		try {
			Test2.ExtractInt("QWE123");
		}catch (NumberFormatException e) {
			System.out.println("Inner catch block: "+e.getMessage());
		}
		
	}
	public static void main(String[] args) {
		try {
			Test2.Division(10, 1);
		}catch (ArithmeticException e) {
			System.out.println("Outer catch block in" +e.getMessage());
		}catch (Exception e) // always keep general catch block 
		{
			System.out.println("General Outer catch block in" +e.getMessage());
		}
	}

}
