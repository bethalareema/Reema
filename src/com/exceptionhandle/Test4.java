package com.exceptionhandle;

import java.util.Scanner;

public class Test4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("main method start");
		System.out.println("Enter the size :");
		
		int n=sc.nextInt();
		int[] arr=new int[2];
		
		try {
			System.out.println("in try");
		arr[0]=10;
		arr[1]=10;
		arr[2]=10;
			for(int i=0;i<arr.length;i++) {
				System.out.println(arr[i]);
			}
		}catch(Exception e) {
			System.out.println("in catch"); 
			e.printStackTrace();
			
			
		}
		System.out.println("main method ended");
	}

}
