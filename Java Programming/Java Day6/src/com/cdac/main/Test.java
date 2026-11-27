package com.cdac.main;

/*
 * Throws : we can define that method may throws exception
 * */
public class Test {
	// this method may cause arithmetic or any type of exception
	public static void Division(int a, int b)  throws ArithmeticException
	{
		
		int c = a/b;  
		System.out.println("Result: "+c);
		
	}
	public static void main(String[] args) {
		try {
			Division(20, 0);
		}catch(ArithmeticException  | NullPointerException ex)
		{
			System.out.println("Exception for "+ex.getMessage());
			
		}
		
	}

}
