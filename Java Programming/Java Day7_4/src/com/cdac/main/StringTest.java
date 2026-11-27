package com.cdac.main;

public class StringTest {
	public static void main1(String[] args) {
		String str1 = "Malkeet";
		String str2 = "Malkeet";
		
		// hashcode is generate based on values
		System.out.println(str1.hashCode());
		System.out.println(str2.hashCode());
		if(str1 == str2) {
			System.out.println("both strings are equals");
		}else {
			System.out.println("both strings are NOT equals");
		}
		
	}
	
	public static void main(String[] args) {
		String str1 = "Malkeet";
		String str2 = new String("Malkeet");
		
		System.out.println(str1.hashCode());
		System.out.println(str2.hashCode());
		if(str1 == str2) {
			System.out.println("both strings are equals");
		}else {
			System.out.println("both strings are NOT equals");
		}
		
	}

}
