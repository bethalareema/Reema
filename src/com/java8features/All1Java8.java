package com.java8features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;



class student{
	
	String name;
	int marks;
	


public student(String name,int marks) {
	
	this.name=name;
	this.marks=marks;
	
    }
}



public class All1Java8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		
		Function<student ,String> f1 =(st)->{
			
			String grade = "";
			
			if(st.marks>=90) {
				grade ="A";
				
			}else if(st.marks>=80) {
				grade="B";
			}else if(st.marks>=70) {
				grade="C";
			}else if(st.marks>=60) {
				grade="D";
			}else if(st.marks>=35) {
				grade="E";
			}else if(st.marks>=35) {
				grade="Jest passed";
			}else {
				grade="F";
			}
			
			return grade;			
		};
		
		Predicate<student> p1 =(st)-> st.marks >75;
		
		Consumer<student> c1=(s)->{
			System.out.println(s.name);
			System.out.println(s.marks);
			System.out.println(f1.apply(s));
			System.out.println("..........................");
			
		};
		
		student s1 =new student("Reema",87);
		student s2 =new student("Mary",67);
		student s3 =new student("Prize",90);
		student s4 =new student("Anu",75);
		student s5 =new student("Reena",60);
		
		student []students = {s1,s2,s3,s4,s5};
		
		for(student s: students) {
			if(p1.test(s)) {
			
				c1.accept(s);
	    	}
		}
		
		System.out.println("main method ended");
	}
}
