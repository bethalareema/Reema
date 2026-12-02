package com.poeratorsprograms;
import java.util.Scanner;
public class PositiveNagitive {
	
//	Check positive, negative, or zero.


	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number :");
	    int s=sc.nextInt();
		
		if(s>=50) {
			System.out.println("positive");
		}else if(s<=0) {
			System.out.println("nagitive");
		}
		else {
			System.out.println("Zero");
		}
		
	}

}
