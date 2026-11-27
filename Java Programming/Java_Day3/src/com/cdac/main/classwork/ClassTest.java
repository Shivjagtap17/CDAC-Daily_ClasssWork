package com.cdac.main.classwork;

import java.util.Scanner;

class Employee2{
	int empId;
	String name;
	int age;
	float sal;
	
	//User-defined default constructor
	public  Employee2() {
		empId =0;
		name =  null;
		age = 0;
		sal = 0.0f;

	}
	/*
	// Shadowing Effect: 
	whenever we provide same  instance variable's name and constructor parameter's name
	to avoid this we have to differentiate both with help oh (this) keyword
	
	 this.instance variable = method variable
	
	public  Employee2(int empId, String name, int age, float sal) {
		empId =empId;
		name =  name;
		age = age;
		sal = sal;
	}
	*/
	
	public  Employee2(int empId, String name, int age, float sal) {
		this.empId =empId;
		this.name =  name;
		this.age = age;
		this.sal = sal;

	}
	
	
	//display method for employee 
	public void Display() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee Id: ");
		empId = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Employee name: ");
		name = sc.nextLine();
		System.out.print("Enter Employee Age: ");
		age = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Employee Salary: ");
		sal = sc.nextFloat();
		
		
		sc.close();
		
	}
	public void DisaplyEmp() {
		System.out.println();
		System.out.print("Employee name: "+name);
		System.out.print("\t Employee Id: "+empId);
		System.out.print("\t Employee Age: "+age);
		System.out.print("\t Empolyee sal: "+ sal+"\n\n");
		
	}
}
public class ClassTest {
	public static void main(String[] args) {
		//As We can't provide value for instance variable it will get their default values by default constr
		Employee2 emp = new Employee2(); // User-defined default constructor get called
		emp.DisaplyEmp();
		
		System.out.println("Employee details that have parameter  ");
		Employee2 emp2 = new Employee2(17,"Shivam",23,72244.0f); // User-defined default constructor get called
		emp2.DisaplyEmp();
	}

}
