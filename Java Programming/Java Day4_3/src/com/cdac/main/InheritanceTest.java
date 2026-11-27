package com.cdac.main;

//Inheritance:
class Test{
	int num1;
	public Test() {
		System.out.println(" constr of Test(Base)");
	}
}

class Test2 extends Test{
	int num2;
	public Test2() {
		System.out.println(" constr of Test2(Derived)");
	}
	
}
class Test3 extends Test2{
	int num2;
	public Test3() {
		System.out.println(" constr of Test3(Derived of Test2)");
	}
	
}

public class InheritanceTest {
	public static void main(String[] args) {
		// when u create derived class instance it will call base  constructor to intialize instance variable of base class
		Test3 t3 =  new Test3();  
				
	}
}
