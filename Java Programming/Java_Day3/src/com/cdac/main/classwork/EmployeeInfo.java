package com.cdac.main.classwork;

import java.util.Scanner;

class Employee{
	int empId;
	String name;
	float sal;
	Scanner sc = new Scanner(System.in);
	public void AcceptDetails() {
		
		System.out.print("Enter Employee Id: ");
		empId = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Employee name: ");
		name = sc.nextLine();
		
	}
	
	public void CalculateSal() {
		System.out.print("Enter Your base Sal: ");
		float basesal = sc.nextFloat();
		 sal = (basesal+ basesal*127/100) + (basesal+ basesal*38/100) +(basesal+ basesal*4/100) +(basesal+ basesal*1/100);
				//DA                         //HRA                      //medical                //travel 
	}
	public void DisaplyEmp() {
		System.out.println("Emaployee name: "+name);
		System.out.println("Employee Id: "+empId);
		System.out.println("Empolyee sal:"+ sal);
	}
	
}


public class EmployeeInfo {
	public static void main(String[] args) {
		Employee emp =  new Employee();
		emp.AcceptDetails();
		emp.CalculateSal();
		emp.DisaplyEmp();
		
	}

}
