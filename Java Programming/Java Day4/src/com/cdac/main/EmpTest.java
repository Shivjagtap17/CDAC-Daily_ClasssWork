package com.cdac.main;

import java.util.ArrayList;
import java.util.Scanner;

class NegetiveAgeException extends Exception{
	public NegetiveAgeException(String msg) {
		super(msg);
	}
}
	class NegetiveSalaryException extends Exception{
		public NegetiveSalaryException(String msg) {
			super(msg);
		}
	}

// Model class  or Domain class
class Employee{
	static int empIdCounter = 100;
	int empId ;
	String name;
	int age;
	float salary;
	
	public Employee() {
		this.empId = empIdCounter++;
		
		//System.out.println("Default constructor called...!");
		
	}
	
	public Employee(int empId, String name, int age, float salary) {
		
		this.empId = empIdCounter++;;
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
	
	
	
}

class EmpManager{
	
	ArrayList<Employee> emplist =  new ArrayList<Employee>();

	public EmpManager() {
		emplist.add(new Employee(101, "Shivam", 24, 77000));
		emplist.add(new Employee(102, "Rahul", 26, 65000));
		emplist.add(new Employee(103, "Amit", 25, 58000));
		emplist.add(new Employee(104, "Priya", 23, 72000));
		emplist.add(new Employee(105, "Sneha", 27, 68000));
	}
	
	
	public void AddEmployee()  throws NegetiveSalaryException , NegetiveAgeException{
		Employee emp = new Employee();
		
		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter EmpId: ");
//		emp.empId = sc.nextInt();
//		sc.nextLine();
		System.out.print("Enter Name: ");
		emp.name = sc.nextLine();
		System.out.print("Enter Age: ");
		emp.age = sc.nextInt();
		if(emp.age < 0) {
			throw new NegetiveAgeException("Age should not less than zero");
		}
		System.out.print("Enter Salary: ");
		emp.salary = sc.nextFloat();
		
		if(emp.salary < 0) {
			throw new NegetiveSalaryException("Salary should not -ve");
		}
		emplist.add(emp);
	}
	
	public void PrintALLEmp() {
		for(Employee e : emplist) {
			System.out.println("EmpID: "+e.empId+" Name: "+e.name+" Age: "+e.age+" SAL: "+e.salary);
		}
		
	}
	
	public void UpdateEmp() throws NegetiveAgeException {
		int eID =0;
		boolean flag = false;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter empId to update:");
		eID = sc.nextInt();
		
		for(Employee e : emplist) {
			
			if(e.empId == eID) {
				flag = true;
				sc.nextLine();
				System.out.print("Enter Name: ");
				e.name = sc.nextLine();
				System.out.print("Enter Age: ");
				e.age = sc.nextInt();
				if(e.age < 0) {
					throw new NegetiveAgeException("Age should not less than zero");
				}
				System.out.print("Enter Salary: ");
				e.salary = sc.nextFloat();
				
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
			
			if(e.empId == eID) {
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
public class EmpTest {
	public static void main(String[] args) {
		EmpManager em = new EmpManager();
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do {
		System.out.println("==============Employee Management System=====================");
		System.out.println("1. view All Employees");
		System.out.println("2. ADD Employee");
		System.out.println("3. Update Employee");
		System.out.println("4. Delete Employee");
		System.out.println("3. Exit ");
		System.out.println("==============================================================");
		System.out.print("Enter your choice: ");
		choice = sc.nextInt();
		switch (choice) {
		case 1:
			em.PrintALLEmp();
			break;
		
		case 2:
			try {
				em.AddEmployee();
			} catch (NegetiveSalaryException e) {
				e.getMessage();
			}catch (Exception e) {
				e.getMessage();
			}
			break;
		
		case 3:
			try {
				em.UpdateEmp();
			} catch (NegetiveAgeException e) {
				e.getMessage();
			}
			break;
		
		case 4:
			em.DeleteEmp();
			break;
		
		case 5:
			System.out.println("Existing From Program.....!!!!");
			break;

		default:
			System.out.println("Invalid choice ");
			break;
		}
	}while(choice != 5);
	}

}
