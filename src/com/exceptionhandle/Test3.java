package com.exceptionhandle;

import java.util.Scanner;

public class Test3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		System.out.println("main method started");
//		System.out.println("Enter the number :");
		
		
		try {
			System.out.println("in try");
			System.out.println("Enter the number :");
			String a=sc.next();
			double s=Integer.parseInt(a);
			System.out.println(s); 
			
		}catch(Exception n) {
			System.out.println("in catch");
			n.printStackTrace();
			
			
			
		}
		
		System.out.println("main method ended");
		
	}

}
