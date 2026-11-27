package com.cdac.main;

/*
 * 2. Fibonacci Series
Write a program to print the first 10 numbers of the Fibonacci series.
 */
public class Fibonacci {
	public static void main(String[] args) {
	
		int n = 10;
		int s = 0;
		int a =0;
		int b =1;
		
		for(int i =0; i<= n; i++) {
			System.out.print(a+" ");
				s = a+b;
				a=b;
				b = s;
				
		}
		System.out.println();
		
	}

}
