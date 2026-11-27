package com.cdac.main;

public class ExceptionIntro {
	public static void Display(String name) {
		// JVM will throw reference of NumberFormatException class 
		int val = Integer.parseInt(name);// EXception may be occur on this line
		System.out.println("Extracted val : "+val);
	}
	public static void main(String[] args) {
		System.out.println("start main");
		//Exception in thread "main" java.lang.NumberFormatException: For input string: "Sd1223"
		// Exception: due to abnormal behaviour of program error occur and program will not continue to next line as  Program crash  
		
		// if there is TRY then it must CATCH or FINALLY
		int a = 10;
		int b =0;
		int c =0;
		try {
			ExceptionIntro.Display("122h3"); 
			try {
				c = a/b;
			}catch(ArithmeticException e) {
				System.out.println("Inner catch block: "+e.getMessage());
			}
		
		}catch(Exception e) // General exception if we don't know what type of exception thrown by JVM
		{
			System.out.println("Outer catch block " +e.getMessage());
			
		}finally {
			// widely used for resource deallocation just like file, DB, sever or any memory connection
		}
		System.out.println("End main");
	}
}
