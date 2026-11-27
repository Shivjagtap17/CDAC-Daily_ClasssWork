package com.cdac.main;

interface Payable {
    double calculatePay();
    
    void describe();
}

class Employee implements Payable {
    private final double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    @Override
    public double calculatePay() {
        return salary;
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////
abstract class Shape {
    abstract double area();

    void describe() {
        System.out.println("This is a shape.");
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}