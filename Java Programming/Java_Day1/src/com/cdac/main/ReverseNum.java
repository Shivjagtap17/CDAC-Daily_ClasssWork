package com.cdac.main;

import java.util.Scanner;

public class ReverseNum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number to reverse : ");
		int num = sc.nextInt();
		
		int temp = num;
		int revno = 0;
		while( temp !=0){
			int digit = temp % 10;
			revno = revno * 10 + digit;
			temp = temp /10;
		}
		System.out.println("Given number : "+num +" Reverse num: "+revno);
	
		sc.close();
	}

}
