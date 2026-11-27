package com.cdac.main.classwork;

//Constructor Chaining

class Test{
	int num1;
	int num2;
	int num3;
	
	public Test() {
		System.out.println("Constr with no-args");
	}
	public Test(int num1) {
		this();
		System.out.println("Constr with 1-args");
	}
	public Test(int num1,int num2) {
		this(num1);
		System.out.println("Constr with 2-args");
	}
}
public class ConstructerTest {
	public static void main(String[] args) {
		Test t1 = new Test(12,34); // 
		
	}
	

}
