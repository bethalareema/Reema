package com.java8features;

interface add{
	
	void addition (int a, int b);
}

public class AddTwoNum {

	public static void main(String[] args) {
		
		add a1=(a,b)->{
			
			int c=a+b;
			
			System.out.println(c);
			
		};
		
		a1.addition(10,20);
		

	}

}
