package com.cdac.main;

import java.util.Scanner;

/*
 * 6. Largest of Three Numbers
Write a program to find the largest among three numbers
 */
public class LargestThreeNum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 1st number: ");
		int a = sc.nextInt();
		System.out.print("Enter 2nd  number: ");
		int b = sc.nextInt();
		System.out.print("Enter 3rd number : ");
		int c = sc.nextInt();
	
		if((a>b) && (a>c)) {
			System.out.println("greater number is : "+ a);
		}else if((b>a) && (b>c)){
			System.out.println("greater number is : "+ b);
		}else {
			System.out.println("greater number is : "+ c);
		}
		
		
		sc.close();
	}
}
