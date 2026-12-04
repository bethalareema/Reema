package com.poeratorsprograms.selecationstaements;

import java.util.Scanner;

public class DicimalToBainary {
	static void binarynumber(int n) {
		int r=0;
		int power=0;
		String binvalu=" ";
		while(n>0) {
			r=n%2;
			n=n/2;
//			binvalu=r+binvalu;
//			binvalu = binvalu + r * (int)Math.pow(2, power);
		}
		System.out.println(binvalu);
		System.out.println(Math.pow(r, power));
		power++;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=sc.nextInt();
		
		binarynumber(n);
		
		
	}

}
