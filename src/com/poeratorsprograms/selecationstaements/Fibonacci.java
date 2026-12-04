package com.poeratorsprograms.selecationstaements;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=sc.nextInt();
		fiboninf(n);

	}
	static void fiboninf(int n){
		int n1=0;
		int n2=1;
		System.out.println(n1);
		System.out.println(n2);
		int sum=0;
		for(int i=1;i<=n-2;i++) {
			sum=n1+n2;
			System.out.println(sum +" ");
			System.out.println("**********");
			if(sum%2==0&&sum%2==1) {
				System.out.println(sum +" ");
			}
//				System.out.println(n1 + " "+"even");}
//			}else {
//				System.out.println(n2 + " "+"odd");
//			}
			//System.out.println(sum +" ");
			n1=n2;
			n2=sum;
			
		}
		
	}

}
