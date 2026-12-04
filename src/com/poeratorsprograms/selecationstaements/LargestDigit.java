package com.poeratorsprograms.selecationstaements;

import java.util.Scanner;

public class LargestDigit {
	 static void islaregestdigit(int n) {
		int r=0;
		int digit=0;
		for(int i=0;i<=n;i++) {
			r=n%10;//347%10=7---34%10=4---3%10=3
			n=n/10;//347/10=34---34/10=3----3/10=3
		
		if(r>digit) {//7>0--4>7--3>7
			digit=r;//7
	}
		}
		System.out.println(digit);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=sc.nextInt();
		
		islaregestdigit(n);
	}

}
