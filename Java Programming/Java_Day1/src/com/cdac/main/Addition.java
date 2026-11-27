package com.cdac.main;
	
	import java.util.Scanner;
	
	public class Addition {
	
	/*
	 * Write the following Java programs.
	1. Add Two Numbers
	 * 
	 */
		
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			
			System.out.print("Enter 1st number : ");
			int a = sc.nextInt();
			System.out.println();
			System.out.print("Enter 2nd number : ");
			
			int b = sc.nextInt();
			int add = a+b;
			System.out.println();
			System.out.println("Addition of two numbers: " + add );
			
		}
	
	}
