package com.abstract1;


//interface tell what to do but not how to do
public interface Animal {
	
 String Ord_name ="Vcube pet Store";
	
//	whethe we declared or not every method 
//	is public abd abstract
	public abstract void sound();
	
	public void walk();

	void eat();
	
	default void run(){
		System.out.println("All animals Can run");
		
	}
	
//	Abstract methods do not specify a body
//	void eit() {
//		
//	}

	
}
