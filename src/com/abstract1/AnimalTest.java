package com.abstract1;

public class AnimalTest {

	public static void main(String[] args) {
		System.out.println(" Welcome to animal park ");
		System.out.println("Orginal name---> :"+ Animal. Ord_name);
//		cannot instantiate the type animal
//		Animal a=new animal();
		
		System.out.println("..........Dog infoo........");
//		Dog obeject can store it into Animal interface 
//		will consider as abstracting with upcasting
		 Animal a1=new Dog();
		 a1.sound();
		 a1.eat();
		 a1.walk();
		 a1.run();
		 System.out.println("................................");
		 
		 System.out.println("..........Cat infoo........");
		Animal c=new Cat();
		c.sound();
		c.eat();
		c.walk();
		c.run();
		System.out.println("...............................");
		System.out.println("..........Monkey infoo........");
		Animal m=new Monkey();
		m.sound();
		m.eat();
		m.walk();
		m.run();
	

	
	}

}

