package com.oops;

public class Student1 extends Person {
	String Clgname;
	Student1(String name,int age,String Clgname){
		super(name,age);
		this.Clgname=Clgname;
		
	}
	void disply() {
		System.out.println("Nmae :"+name);
		System.out.println("Age :"+age);
		System.out.println("ClgName :"+Clgname);
	}
	

	public static void main(String[] args) {
		
		Student1 s=new Student1("Reema",21,"St marys");
		
		s.disply();
		 
		 

	}

}
