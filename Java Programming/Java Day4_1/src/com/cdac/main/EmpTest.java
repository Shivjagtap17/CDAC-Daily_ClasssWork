package com.cdac.main;


import java.util.Scanner;

import com.cdac.controller.EmpManager;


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
		System.out.println("=============================================================");
		
		System.out.print("Enter your choice: ");
		choice = sc.nextInt();
		switch (choice) {
		case 1:
			em.PrintALLEmp();
			break;
		
		case 2:
			em.AddEmployee();
			break;
		
		case 3:
			em.UpdateEmp();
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
