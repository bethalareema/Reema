package com.arrays;

public class SmallestElement {

	public static void main(String[] args) {
//		int[][]arr= {{120,36,45,56,67},{45,56,87,987}};
		
		int [][]arr=new int [2][3];	
		
		arr[0][0]=45;
		arr[0][1]=100;
		arr[0][2]=1400;
		
		arr[1][0]=39;
		arr[1][1]=100;
		arr[1][2]=1200;
		
		int smallest=arr[0][0];
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]<smallest) {
					smallest=arr[i][j];
				}
				
			}
			System.out.println( );
		}
		System.out.println("Smallest elament is :"+smallest);
		
	}

}
