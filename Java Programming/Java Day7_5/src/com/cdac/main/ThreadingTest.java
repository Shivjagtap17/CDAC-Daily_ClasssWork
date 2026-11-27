package com.cdac.main;

class GenTable implements Runnable{
	int Number;
	public GenTable() {
		
	}
	public GenTable(int Number) {
		this.Number = Number;
		
	}
	
	public void GenerateTable(int num) {
		for(int i =1; i<=num;i++) {
			System.out.println(num+" * "+i +" = "+num*i );
		}
	}
	@Override
	public void run() {
		GenerateTable(this.Number);
		
	}
	
}

public class ThreadingTest {
	public static void main(String[] args) {
		GenTable gen =new GenTable();
		gen.GenerateTable(10);
		
	}
	


}
