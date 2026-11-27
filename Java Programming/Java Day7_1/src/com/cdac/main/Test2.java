package com.cdac.main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;

	class Student1 {
		Integer ROllNo;
		String Name;
		int age;
		Float fees;
		
		public Student1() {
		
	}

	public Student1(int ROllNo, String name, int age, float fees) {
		
		this.ROllNo = ROllNo;
		this.Name = name;
		this.age = age;
		this.fees = fees;
	}

	@Override
	public String toString() {
		return "Student1 [ROllNo=" + ROllNo + ", Name=" + Name + ", age=" + age + ", fees=" + fees + "]";
	}
	
	
	
	
}
	class NameComperator implements Comparator<Student1>{

		@Override
		public int compare(Student1 o1, Student1 o2) {
			// String class already implements compareTo we can directly used it
			return o1.Name.compareTo(o2.Name);
		}
		
	}
	
	class AgeComperator implements Comparator<Student1>{

		@Override
		public int compare(Student1 o1, Student1 o2) {
			if(o1.age > o2.age) {
				return 1;
			}
			if(o1.age < o2.age){
				return -1;
			}
			return 0;
		}
		
	}
public class Test2 {
	
	// Implementing comparator using class 
	public static void main1(String[] args) {
		ArrayList<Student1> slist = new ArrayList<Student1>();

		slist.add(new Student1(101, "Shivam", 24, 50000.0f));
		slist.add(new Student1(102, "Rahul", 23, 45000.0f));
		slist.add(new Student1(103, "Amit", 25, 55000.0f));
		slist.add(new Student1(104, "Priya", 22, 48000.0f));
		slist.add(new Student1(105, "Sneha", 24, 52000.0f));
		
		Collections.sort(slist, new NameComperator() );
		System.out.println("Sorting based on name of students");
		for(Student1 s : slist) {
			
			System.out.println(s);
		}
		System.out.println();
		Collections.sort(slist, new AgeComperator());
		System.out.println("Sorting based on Age of students");
		for(Student1 s : slist) {
			
			System.out.println(s);
		}
	}
	// Implementing comparator using ananymous class
	public static void main2(String[] args) {
		ArrayList<Student1> slist = new ArrayList<Student1>();

		slist.add(new Student1(101, "Shivam", 24, 50000.0f));
		slist.add(new Student1(102, "Rahul", 23, 45000.0f));
		slist.add(new Student1(103, "Amit", 25, 55000.0f));
		slist.add(new Student1(104, "Priya", 22, 48000.0f));
		slist.add(new Student1(105, "Sneha", 24, 52000.0f));
		
		
		Comparator<Student1> feesComp = new Comparator<Student1>() {

			@Override
			public int compare(Student1 o1, Student1 o2) {
				return o1.fees.compareTo(o2.fees);
			}
			
		};	
		Collections.sort(slist, feesComp);
		System.out.println("Sorting based on fees of students using anonymous class");
		for(Student1 s : slist) {
			
			System.out.println(s);
		}
		
		System.out.println();
		Comparator<Student1> rollComp = (o1, o2) -> o1.ROllNo.compareTo(o2.ROllNo);
		Collections.sort(slist, rollComp);
		
		System.out.println("Sorting based on RollNo of students using lambda function");
		for(Student1 s : slist) {
			
			System.out.println(s);
		}
	}
	// Implementing Stream API on collection
	public static void main(String[] args) {
		ArrayList<Student1> slist = new ArrayList<Student1>();

		slist.add(new Student1(101, "Shivam", 24, 50000.0f));
		slist.add(new Student1(102, "Rahul", 23, 45000.0f));
		slist.add(new Student1(103, "Amit", 25, 55000.0f));
		slist.add(new Student1(104, "Priya", 22, 48000.0f));
		slist.add(new Student1(105, "Sneha", 24, 52000.0f));
		
		// filtering collection using stream API
		slist.stream().filter(o->o.age > 24).forEach(e->System.out.println(e));
		
		slist.
		stream().
		filter(o->o.Name.startsWith("S")).
		forEach(s->System.out.println(s));
		
	}
	
	

}
