package com.cdac.main;

public class TestDemo1 {
	// static method can access with class name
	static int Add(int x, int y) {
		
		return x+y;
	}
	
	public static void main(String[] args) {
		
		
		int sum = TestDemo1.Add(10,30); // call by value 
		
		System.out.println("After calling method sum is: "+sum);
		
		
	}

}
