package com.arrays;

public class AverageOfAllElements {

	public static void main(String[] args) {
		int [][]arr=new int [3][4];
		
		arr[0][0]=10;
		arr[0][1]=30;
		arr[0][2]=60;
		arr[0][3]=30;
		
		arr[1][0]=20;
		arr[1][1]=80;
		arr[1][2]=90;
		arr[1][3]=300;
		
		arr[2][0]=50;
		arr[2][1]=70;
		arr[2][2]=100;
		arr[2][3]=212;
		
		int sum=0;
		int avg=0;
		
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
				sum=sum+arr[i][j];
				avg=sum/12;
			}
			System.out.println( ); 
		}
//		avg=sum/12;
		System.out.println("Avg :"+avg);
				
	
	}

}
