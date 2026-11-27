package com.cdac.main;

import java.util.Scanner;

class Employee{
	int EmpId;
	String Name;
	static String org;
	
	public Employee() {
		
	}
	public Employee(int empId, String name) {
		
		EmpId = empId;
		Name = name;
	}
	
	public void AccceptRecord() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter empId: ");
		this.EmpId = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter name: ");
		this.Name = sc.nextLine();
		
	}
	
	public void printRecord() {
		// instead calling differently we can call on instance method
		Employee.printOrg();
		System.out.println("EmpID: "+this.EmpId+ " Name: "+this.Name);
	}
	static void printOrg() {
		System.out.println("Organzation: "+Employee.org);
	}
	
	//Static Block we get execute when 1st object get created
	static{
		Employee.org = "C-DAC Mumbai Org ";
		}
	
	
}
public class Test {
	
	public static void main(String[] args) {
		// create emp array
		
		Employee empArr[] = new  Employee[3];
		
		// we initialize employee with array of ref
		for(Employee e : empArr) {
			
			e = new Employee();
			e.AccceptRecord();
			e.printRecord();
		}
		
		/*
		  It we throw error bcz we try to invoke accept method on null Employee reference
		// Accept Emp Data
		for(Employee e : empArr) {
			
			e.AccceptRecord();  Cannot invoke "com.cdac.main.Employee.AccceptRecord()" because "e" is null
		}
		// Print Emp Data
		for(Employee e : empArr) {
			
			e.printRecord();
		}
		*/
	}
	
	public static void main1(String[] args) {
		Employee emp  = new Employee();
		emp.AccceptRecord();
		emp.printRecord();
		
		//Employee.printOrg();
	}

}
