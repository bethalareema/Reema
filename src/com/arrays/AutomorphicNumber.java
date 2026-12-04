package com.arrays;

import java.util.Scanner;

public class AutomorphicNumber {
	static boolean isautomorphic(int n) {

	    boolean result = false;
	    int r = n;//25
	    int square = n * n;//25*25=625
	    int count = 0;

	    while (r > 0) {//25>0--true
	        r = r / 10;//25/10---2
	        count++;//0+1--1
	    }

	    int temp = n;//25

	    for (int i = 0; i < count; i++) {

	        int last = square % 10;//625%10---5
	        
	        square = square / 10;//625/10---2

	        int digit = temp % 10;//25%10---5
	        
	        temp = temp / 10;//5/10--0

	        if (last != digit) {
	            System.out.println("It is not an Automorphic number");
	            return false;
	        }
	    }

	    System.out.println("It is an Automorphic number");
	    return true;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=sc.nextInt();
	
		isautomorphic(n);
		
		
		
	}

}
