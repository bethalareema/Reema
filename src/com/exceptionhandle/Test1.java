package com.exceptionhandle;

import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
		
		System.out.println("Main method started !!");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first Number :");
		int n=sc.nextInt();
		System.out.println("Enter the second Number :");
		int n1=sc.nextInt();
		
//		String a="one";
//		int x=Integer.parseInt(a);
		
		try {
			System.out.println("in try");
			System.out.println(10/0);
		}catch(ArithmeticException d) {
			System.out.println("in catch");
			d.printStackTrace();
		}
		
		try {
			System.out.println("in try");
			String a="one";
			int x=Integer.parseInt(a);
			System.out.println();
		}catch(Exception e){
			System.out.println("Catch");
			e.printStackTrace();
			
		}
		
		
		System.out.println("Main method Ended !!");

	}

}
