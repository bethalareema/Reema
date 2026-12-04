package com.exceptionhandle;

import java.util.Scanner;

public class Atm {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the your amount :");
		int n=sc.nextInt();
		System.out.println("Enter the withdraw amount :");
		double n1=sc.nextDouble();
		
		try {
			System.out.println("in try");
			System.out.println(10/0);
			
		}catch(Exception e) {
			System.out.println("in catch");
			e.printStackTrace();
			
		}
		
		System.out.println("main method ended");

	}

}
