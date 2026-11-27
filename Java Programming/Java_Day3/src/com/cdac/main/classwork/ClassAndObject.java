package com.cdac.main.classwork;

import java.util.Scanner;

class Employee1{
	// All are following are instance fields
	int empId;
	String name;
	float sal;
	int age;
	
	//	Instance method
	public void DisplayEmp() {
		
	}
	
	public void AcceptVal() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee Id:  ");
		empId= sc.nextInt();
		sc.nextLine();// nextInt() close with /n character so control directly goes to next input
		System.out.print("Enter Employee Name:  ");
		name= sc.nextLine();
		System.out.print("Enter Employee Salary:  ");
		sal= sc.nextFloat();
		System.out.print("Enter Employee Age:  ");
		age= sc.nextInt();
				
		sc.close();	
	}
}

public class ClassAndObject {
		
	public static void main(String[] args) {
		Employee1 emp = new Employee1();
		//emp.AcceptVal();
		
	}

}
