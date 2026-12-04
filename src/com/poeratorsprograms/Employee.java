package com.poeratorsprograms;
import java.util.Scanner;
public class Employee {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter performance rating :");
		int rating=sc.nextInt();
		
		if(rating>=5) {
			System.out.println("Employee is eligible for a performance bonus");
		}else {
			System.out.println("Employee are not eligible for a performance bonus");
		}
	
	}

}
