package com.poeratorsprograms.selecationstaements;

import java.util.Scanner;

public class Reverseorder {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Alphabets :");
		char value=sc.next().charAt(0);
		Alphabets(value);
	}
	
	static void Alphabets(char n) {
		for( char i='Z';i>=n;i--) {
			System.out.println(i);
			
		}
		
	}

}
