package com.arrays;

public class SumOfAllElements {

	public static void main(String[] args) {
		
		int[][]arr=new int [3][4];
		
		arr[0][0] = 10;
		arr[0][1] = 20;
		arr[0][2] = 30;
		arr[0][3] = 40;

		arr[1][0] = 50;
		arr[1][1] = 60;
		arr[1][2] = 70;
		arr[1][3] = 80;

		arr[2][0] = 90;
		arr[2][1] = 100;
		arr[2][2] = 110;
		arr[2][3] = 120;
		
        int sum=0;
		for(int i=0;i<arr.length;i++) {
//			int sum=0;
//			
			for(int j=0;j<arr[i].length;j++) {
				
				System.out.print(arr[i][j]+" ");
				sum=sum+arr[i][j];
				
			}
			System.out.println( );
//			System.out.println("sum :"+ sum);
		}
		System.out.println( );
		System.out.println("----> sum :"+ sum);


				
	
	}

}
