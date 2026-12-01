package com.arrays;

public class Test2 {

	

		public static void main(String[] args) {
		System.out.println("main method start");
		
		String number[]=new String[5];
		
		number[0]="Reema";
		number[1]="Anu";
		number[2]="smile";
		number[3]="mary";
		number[4]="prize";
		
		
//		for(int i=0;i<number.length;i++) {
//		
//			System.out.println(number[i]);
//		
//		}
		for(String name:number) {
			System.out.println(name);
		}
		
	}

}
