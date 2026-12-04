package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSorting {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetr the Size :");
		int size=sc.nextInt();
		
		
		int arr[]=new int [size];
		
		
//				int arr[]= {1,20,48,60,50,70,68,29};
		
//				System.out.println("Befor of Sorting :");
//				System.out.println(Arrays.toString(arr));
				
				int temp=0;
				System.out.println("Enter the Elements :");
				
				for(int i=0;i<arr.length;i++) {	
					arr[i]=sc.nextInt();
					for(int j=0;j<arr.length-1-i;j++) {
						if(arr[j]>arr[j+1]) {
							temp=arr[j];
							arr[j]=arr[j+1];
							arr[j+1]=temp;
						}
						
					}
				}
			
				System.out.println("After sorting :");
				System.out.println(Arrays.toString(arr));

	}

}
