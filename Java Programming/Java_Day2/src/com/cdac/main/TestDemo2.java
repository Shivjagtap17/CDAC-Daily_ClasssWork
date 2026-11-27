package com.cdac.main;

public class TestDemo2 {
	
	static void UpdateVal(int x, int y) {
		x++;
		y++;
	}
	
	public static void main(String[] args) {
		int a =100, b =200;
		UpdateVal(a,b);
		System.out.println("a and b value before calling "+"a="+a+" b= "+b);
		// Due to the version issue it may not work in java 1.17 for this  we have use version 1.8
		//UpdateVal(ref a,ref b);
		System.out.println("a and b value before calling "+"a="+a+" b= "+b);
		
	}

}
