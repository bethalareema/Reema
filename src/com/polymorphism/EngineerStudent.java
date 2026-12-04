package com.polymorphism;

public class EngineerStudent extends Student {
	
 public void calculateGrade(int markes) {
	
		 if(markes>80) {
			 System.out.println("Engineering Student markes :");
			 System.out.println("Grade : A");
			 
		 }
		 else if(markes >=80&& markes<=90) {
			 System.out.println("Grade : B");
		 }
		 else if(markes>=60 && markes<=80) {
			 System.out.println("Grsde :C");
		 }
		 else if(markes>40 && markes<=60) {
			 System.out.println("Grade : D");
		 }
		 else if(markes>35 && markes<=40) {
			 System.out.println("Grade :E ");
		 }
		 else if(markes>25 && markes<=35) {
			 System.out.println("Grade :F");
		 }
		

}

		
	}


