package com.arrays;

public class LargestElement1 {

	public static void main(String[] args) {

		int arr[] = { 12, 34, 45, 60, 80, 58 };

		int largest = arr[0];
//		int smallest = Integer.MAX_VALUE;
		int smallest=arr[0];
		int count=0;
		int count1=0;
		

		for (int i = 0; i < arr.length; i++) {
			if (largest < arr[i]) {
				largest = arr[i];
			}
		
			if (arr[i] < smallest) {
				smallest = arr[i];
			}
			if(arr[i]%2==0) {
				System.out.println("even :"+arr[i]);
				count++;
			}else {
				System.out.println("odd :"+arr[i]);
				count1++;
			}
		}
//			for(int i=0;i<arr.length;i++) {
//				if(arr[i]<smallest) {
//					smallest=arr[i];
//				}
//			
//			}
		
		System.out.println("largest :" + largest);
		System.out.println("smallest :" + smallest);
		System.out.println("even :" + count);
		System.out.println("odd :" + count1);
		

	}
}