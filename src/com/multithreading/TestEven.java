package com.multithreading;

public class TestEven extends Thread {
	
	public void run() {
		for(int i=2;i<=20;i+=2) {
			System.out.println("Even :"+i);
		}
	}
}
	
  class TestOdd1 extends Thread{
		
		public void run() {
			for(int i=1;i<=19;i+=2) {
				System.out.println("Odd :"+i);
			}
		}
		
		
	}
    
  class main{
	  
	public static void main(String[] args) {
		
		TestEven te=new TestEven();
		te.start();
		TestOdd1  te1=new TestOdd1 ();
		te1.start();
		
	}

	}


