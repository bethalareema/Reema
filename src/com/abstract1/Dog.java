package com.abstract1;

public class Dog implements Animal{

	 static  String name="";
	@Override
	public void sound() {
		System.out.println("Dog Sound like bow bow !!");
		
	}

	@Override
	public void eat() {
		System.out.println("Dog eats mostly non-vag !!");
		
		
	}
	
	public void walk() {
		System.out.println("Dog can walk and run like anything ");
	}

}
