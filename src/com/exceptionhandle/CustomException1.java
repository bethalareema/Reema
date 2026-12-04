package com.exceptionhandle;

import java.util.Scanner;

public class CustomException1 {

	public static void main(String[] args) throws Exception {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Age :");
		int age=sc.nextInt();
		
		if(age>=18) {
			System.out.println("Registration Successfully Completed !!");
		}else {
			throw new InputageException();
		}
		
		System.out.println("enter the password :");
		String password=sc.next();
		int len=password.length();
		System.out.println(len);
		
		if(len>=8) {
			System.out.println("Password is correct !!");
		}else {
			throw new InputPasswordException();
		}
		
		System.out.println("main method ended");
		
	
		

	}

}
