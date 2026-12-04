package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Jagged {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=sc.nextInt();
		
		int [][]arr=new int [3][];//0 1 2
		
		arr[0]=new int [3];
		arr[1]=new int [4];
		arr[2]=new int [2];
		
		arr[0][0] =70;
		arr[0][1] =90;
		arr[0][2] =60;
		
		arr[1][0] =10;
		arr[1][1] =50;
		arr[1][2] =30;
		arr[1][2] =39;
		
		arr[2][0] =50;
		arr[2][1] =40;
		
		


			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr[i].length;j++) {
					System.out.print(arr[i][j]+" ");
				}
				System.out.println( );
			}
			System.out.println(Arrays.toString(arr));
	}

}
