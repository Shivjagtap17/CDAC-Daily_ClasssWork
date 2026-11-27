package com.cdac.main;

//class Task extends Thread{
//	
//}

class Task implements Runnable{

	@Override
	public void run() {
		System.out.println("Start thread ");
	}
	
}
public class Program  {
	public static void main(String[] args) {
		Runnable run = new Task();
		Thread t = new Thread(run);
		
		
		
	}
}
