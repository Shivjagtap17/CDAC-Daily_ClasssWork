package com.cdac.main;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayIntro {
	public static void main(String[] args) {
		// Array is homogenous array and static in nature
		// we can't change array size in dynamically
		// base address is used for indexing while it consider as arr[base_add + i * size(DT)]
		Scanner sc = new Scanner(System.in);
		
	//datatype  [] =  new datatype[size]
		int arr[] = new int[5];
		
//		for(int i =0; i5<arr.length-1; i++) {
//			System.out.print("Enter number in array at :"+arr[i]+" index ="+ sc.nextInt());
//		}
		
		// Way to initialize array
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 3;
		arr[3] = 80;
		arr[4] = 5;
		/*
		// for print values in array
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		
		int sum1 = 0;
		for(int i =0; i<arr.length-1; i++) {
			System.out.print("Element in Array: "+arr[i]+"\n");
			sum1+=arr[i];
		}
		System.out.print("Sum of Array: "+sum1);
		// sum of array
		int sum = arr[0] + arr[1] + arr[2] + arr[3] + arr[4];
		System.out.println("Sum of array:"+sum);
		
		*/
		
	
		// Sorting is done in array 
	  Arrays.sort(arr);
	  for(int i =0; i<arr.length-1; i++) {
			System.out.print("Element in Array: "+arr[i]+"\n");
	  }
	  //System.out.println(arr);
	}

}
