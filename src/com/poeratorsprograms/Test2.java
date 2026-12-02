package com.poeratorsprograms;

import java.util.Scanner;

public class Test2 {
	
//	Check even or odd.
//	Check pass or fail.



	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.err.println("Enter Number:");
		int result=sc.nextInt();
		
//		if(result % 2==0) {
//			System.out.println("evan");
//		}else {
//			System.out.println("odd");
//		}
		
		if(result>=0&&result<=100) {
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}

	}
}