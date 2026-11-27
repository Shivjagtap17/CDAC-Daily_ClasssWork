package com.cdac.main;


class Shape {
	float area;
	float perimeter;
	
	public void printArea() {
		System.out.println("The Area: "+ this.area);
	}
	public void printPerimeter() {
		System.out.println("The Perimeter: "+ this.perimeter);
	}
	
	void CalculateArea() {
		System.out.println("Shape calculate medthod");
	}
	
}

class Circle extends Shape{
	float radius;
	
	public Circle(float radius) {
		this.radius = radius;
	}
	
	public Circle() {
	}

	@Override
	void CalculateArea() {
		this.area = (float)Math.PI*this.radius*this.radius;
	}


}
public class ShapeTest {
	
	public static void main(String[] args) {
		// Java has the concept of a virtual method, but Java does not have a virtual keyword like C++.
		// every non-static and non-private method is virtual method
		//Up-Casting 
		Shape s = new Circle(10); //late binding / dynamic method dispatch / Runtime-polymorphism
		//s.radius= 7;
		s.CalculateArea();
		s.printArea();
		
		/* Runtime-polymorphism  must Condition:
		 * 1.Is-A relationship 
		 * 2.Method overriding
		 * 3.Up-casting
		 * 4.Virtual method(non-static and non-private method)
		 *
		 * */
		
	}
	
	public static void main1(String[] args) {
		Circle c1 = new Circle();// early binding / complier will decide which method will bind to object
		//c1.radius= 7;
		c1.CalculateArea();
		c1.printArea();
				
	}

}
