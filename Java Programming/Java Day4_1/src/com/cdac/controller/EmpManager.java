package com.cdac.controller;

import java.util.ArrayList;
import java.util.Scanner;

import com.cdac.model.Employee;

public class EmpManager{
	
	ArrayList<Employee> emplist =  new ArrayList<Employee>();

	public EmpManager() {
		emplist.add(new Employee(101, "Shivam", 24, 77000));
		emplist.add(new Employee(102, "Rahul", 26, 65000));
		emplist.add(new Employee(103, "Amit", 25, 58000));
		emplist.add(new Employee(104, "Priya", 23, 72000));
		emplist.add(new Employee(105, "Sneha", 27, 68000));
	}
	
	
	public void AddEmployee() {
		Employee emp = new Employee();
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter EmpId: ");
		//emp.empId = sc.nextInt();
		emp.setEmpId(sc.nextInt());
		sc.nextLine();
		System.out.print("Enter Name: ");
		//emp.name = sc.nextLine();
		emp.setName(sc.nextLine());
		System.out.print("Enter Age: ");
		//emp.age = sc.nextInt();
		emp.setAge(sc.nextInt());
		System.out.print("Enter Salary: ");
		//emp.salary = sc.nextFloat();
		emp.setSalary(sc.nextFloat());
		
		emplist.add(emp);
		
		System.out.println("Employee Record Addded Suceesfully...!!!");
	}
	
	public void PrintALLEmp() {
		for(Employee e : emplist) {
			System.out.println("EmpID: "+e.getEmpId()+" Name: "+e.getName()+" Age: "+e.getAge()+" SAL: "+e.getSalary());
		}
		
	}
	
	public void UpdateEmp() {
		int eID =0;
		boolean flag = false;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter empId to update:");
		eID = sc.nextInt();
		
		for(Employee e : emplist) {
			
			if(e.getEmpId() == eID) {
				flag = true;
				sc.nextLine();
				System.out.print("Enter Name: ");
				//e.name = sc.nextLine();
				e.setName(sc.nextLine());
				System.out.print("Enter Age: ");
				//e.age = sc.nextInt();
				e.setAge(sc.nextInt());
				System.out.print("Enter Salary: ");
				//e.salary = sc.nextFloat();
				e.setSalary(sc.nextFloat());
				System.out.println("Employee Record Update.....");
				break;
				
			}
		}
		if(flag == false) {
			System.out.println("Employee Record is not found");
		}
	}
	
	public void DeleteEmp() {
		int eID =0;
		boolean flag = false;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter empId to delete:");
		eID = sc.nextInt();
		
		for(Employee e : emplist) {
			
			if(e.getEmpId() == eID) {
				flag = true;
				sc.nextLine();
				emplist.remove(e);
				System.out.println("Employee Record Deleted.....");
				break;
				
			}
		}
		if(flag == false) {
			System.out.println("Employee Record is not found");
		}
	}
}
