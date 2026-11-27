package com.cdac.main;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class Test {
	public static void main(String[] args) {
		Integer a1 = new Integer(110);
		
		Class<?> gc = a1.getClass();
		Constructor<?> cc[] = gc.getConstructors();
		System.out.println(gc.getName());
		System.out.println(gc.getSimpleName());
		
		Method mlist[] = 	gc.getMethods();
		System.out.println("Class with its Methods name ");
		for(Method m : mlist) {
			System.out.print(m.getName() + "\t");
		}
		
		System.out.println("Class with its Constructor name ");
		for(Constructor<?> c : cc) {
			System.out.print(c.getName() + "\t");
		}
	}

}
