package com.exceptionhandle;

import java.util.InputMismatchException;
import java.util.Scanner;


public class StudentPortal {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the a number :");
//		int n=sc.nextInt();
		
		try {
			String name="Null";
			System.out.println("Student name :"+name.length());
			
		}catch(NullPointerException npe){
			System.out.println("NullPointerException");
			npe.printStackTrace();
		}
		
		try {
			
			System.out.println("Enter the age :");
			int n2=sc.nextInt();
			System.out.println();
		
		}catch(InputMismatchException ime){
			System.out.println("InputMissMachingException");
			ime.printStackTrace();
		}
		
		try {
			System.out.println("Enter the avg Markers :");
			int avgMarkers=sc.nextInt();
			System.out.println("Enter the total markes :");
			int total=sc.nextInt();
			System.out.println("Enter the Subject  :");
			int subject=sc.nextInt();
			
			 avgMarkers=total/subject;
			System.out.println("Avrge markes :"+avgMarkers);
			
		}catch(ArithmeticException   e) {
			System.out.println("Number of Students Avg Markers");
			e.printStackTrace();
		}
		
		try {
			System.out.println("Enter the size :");
			int size=sc.nextInt();
			int[]arr=new int[size];
			
			
			
		}catch(Exception e1) {
			
		}
		
		System.out.println("main method ended");
		
	}

}
