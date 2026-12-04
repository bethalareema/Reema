package com.poeratorsprograms.selecationstaements;

import java.util.Scanner;

public class ArmstrongNumber {
	static void isarmstrong(int n) {
//		boolean result=false;
		int temp=n;
		int r=0;
		int sum=0;
		for(int i=0;i<=n;i++) {
			r=temp%10;//371%10=1---37%10=7---3%10=0
			temp=temp/10;// 371/10=37--37/10=3--3/10=0
			sum=temp+r*r*r;//371-->3-->3*3+7*3+1*3--->27+343+1=371
		}
		
		
		if(sum==temp) {
			System.out.println("This Number Armstrong number");
			
	}else {
		System.out.println("This Number not a Armstrong number");			
	}
		
		
//		}
//		if(temp==sum) {
//			return true;
//		}
//		return result;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=sc.nextInt();
		
//		boolean result=isarmstrong(n);
		isarmstrong(n);

//		if(n>0) {
//			System.out.println("This Number Armstrong number");
//		}else {
//			System.out.println("This Number not a Armstrong number");			
//			
//		}
	}
		

	}

