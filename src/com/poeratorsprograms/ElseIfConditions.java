package com.poeratorsprograms;
import java.util.Scanner;

public class ElseIfConditions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Marks :");
		int marks=sc.nextInt();
		
		if(marks>100) {
			System.out.println("Exelent-A");
	
		}else if(marks>90){
			System.out.println("very Good-B");
		}else if(marks>80){
			System.out.println("Good-C");
			
		}else if(marks>60){
			System.out.println("avreage-D");
			
		}else if(marks>40){
			System.out.println("bad-E");
			
		}else{
			System.out.println("Faile");
			
		}

	}

}
