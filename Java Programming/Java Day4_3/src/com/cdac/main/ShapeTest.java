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
		
		//Up-Casting 
		Shape s = new Circle(10); 
		
		
		Circle c  = (Circle)s; // Down-Casting
		
		
		
	
		
	}
	


}
