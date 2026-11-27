package com.cdac.main;

import java.util.TreeSet;

// Comparable implementing ways:
//1.class
//2.Ana
//
class Student implements Comparable<Student>{
	int RollNo;
	String Name;
	
	/*compareTo create 3 type of result
	 * 1. if(O1 > O2) then return 1
	 * 2. if(O1 < O2) then return -1
	 * 3. else 0
	 * */
	@Override
	public int compareTo(Student o) {
		if(this.RollNo > o.RollNo) {
			return 1;
		}
		if(this.RollNo < o.RollNo){
			return -1;
		}
		return 0;
		
	}
}
public class Test {
	public static void main(String[] args) {
		TreeSet<Student> stset = new TreeSet<Student>();

	}
}
