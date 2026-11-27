package com.cdac.main;

import java.util.HashMap;
import java.util.Map;

class Employee{
	
	int EmpId;
	String Name;
	int age;
	float Sal;
	
	
	public Employee() {
		
	}


	public Employee(int empId, String name, int age, float sal) {
	
		EmpId = empId;
		Name = name;
		this.age = age;
		Sal = sal;
	}


	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", Name=" + Name + ", age=" + age + ", Sal=" + Sal + "]";
	}
	
	
}

class Address {
	int FlatNo;
	String BuildingName;
	String city;
	
	
	public Address() {
		
	}


	public Address(int flatNo, String buildingName, String city) {
		
		FlatNo = flatNo;
		BuildingName = buildingName;
		this.city = city;
	}


	@Override
	public String toString() {
		return "Address [FlatNo=" + FlatNo + ", BuildingName=" + BuildingName + ", city=" + city + "]";
	}
	
	
}

public class MapIntro {
	public static void main(String[] args) {
		Employee emp = new Employee(101,"Sahil",34,2345.34f);
		
		Address empAdd = new Address(702, "Adhiraj Gardan", "Thane");
		
		HashMap<Employee,Address> map  = new HashMap<Employee, Address>();
		
		map.put(emp, empAdd);
		
		for(Map.Entry<Employee,Address> entry : map.entrySet()) {
			System.out.println("Name:"+entry.getKey().Name +" City: "+entry.getValue().city);
			
		}
		
	}

}
