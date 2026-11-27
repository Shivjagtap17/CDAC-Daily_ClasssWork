package com.cdac.model;

public class Employee{
	private int empId;
	
	private String name;
	
	private int age;
	
	private float salary;
	
	
	
	
	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	public Employee() {
		System.out.println("Default constructor called...!");
		
	}
	
	public Employee(int empId, String name, int age, float salary) {
		
		this.empId = empId;
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
	
	
	
}
