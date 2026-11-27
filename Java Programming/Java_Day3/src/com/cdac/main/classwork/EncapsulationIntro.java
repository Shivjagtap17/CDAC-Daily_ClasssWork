package com.cdac.main.classwork;

import java.util.Scanner;

class Employe{
	
	private int empId;
	private String name;
	private int age;
	private float sal;
	
	public int getEmpId() {
		return empId;
	}


	public void setEmpId(int empId) {
		this.empId = empId;
	}
	
	//User-defined default constructor
	public  Employe() {
		empId =0;
		name =  null;
		age = 0;
		sal = 0.0f;

	}

	
	public  Employe(int empId, String name, int age, float sal) {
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
public class EncapsulationIntro {
	public static void main(String[] args) {
	Employe emp  = new Employe();
	emp.DisaplyEmp();
	}

}
