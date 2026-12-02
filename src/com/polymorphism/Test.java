package com.polymorphism;

public class Test {
	
	
// byte---short---int---long----float---double
	public  void main(String[] args) {
		 addition();
		 addition(100);
		 addition(10,10);
	 }
	
	void addition(int a,float b) {
		System.out.println("no_arg int,float addition constracuted"+a +b);
	}
	
//	void addition(int b,int a) {
//		System.out.println("no_arg float,int addition constracuted"+a +b);
//	}
	
	void addition(float a,float b) {
		System.out.println("no_arg float,float addition constracuted"+a +b);
	}
	
//	void addition(float a,int b) {
//		System.out.println("no_arg flat,int addition constracuted"+a +b);
//	}
	
	 
		
		void addition() {
			System.out.println("no arg addition constracuted");
		}
//		void addition(int i) {
//			System.out.println("no_arg int addition constracuted"+i);
//		}
		
		void addition(float i) {
			System.out.println("no_arg int addition constracuted"+i);
		}
		
		void addition(double i) {
			System.out.println("no_arg int addition constracuted"+i);
		}
		
	

}
