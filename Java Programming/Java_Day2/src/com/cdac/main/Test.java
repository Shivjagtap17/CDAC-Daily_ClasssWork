package com.cdac.main;

 class TestDemo {
	
	public static void Display() {
		System.out.println("Hello from display....!!!");
	}
	
	public static void Show() {
		System.out.println("Hello from show....!!!");
	}
	public static void main(String[] args) {
		
		
		//Test.Display();
		
		//Standard way to call static method classname.method() 
		//Test.Show();
		
	}
	
}

	public class Test{
		public static void main(String[] args) {
			/* We can call another method of class from its class name 
			 
			 */
			
			//className.Method()
			TestDemo.Show();
		}
	}


