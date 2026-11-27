package com.cdac.main;

public class Student {
	/*
	 * fields/  data members/ instance variable 
	 */
	int RollNo;
	int Age;
	float fees;
	String name;
	
	// display for student
	void PrintDetails() {
		System.out.println("Student Details are Rollno= "+ RollNo+" name = "+ name +" age= "+Age+" fees= "+fees);
	}
	
	
	public static void main(String[] args) {
		new Student();// Anonymous instance
		
		Student s1 = new Student();
		
		s1.RollNo = 8042;
		s1.Age=24;
		s1.fees =177000.00f;
		s1.name = "Shivam";
		
		s1.PrintDetails();// its pass own address printDetail
		
	}

}
