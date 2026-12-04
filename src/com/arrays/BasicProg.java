package com.arrays;

public class BasicProg {

	public static void main(String[] args) {
		
		//declaration
		int[]ages;
		
		//creatino
		
		ages=new int[5];
		
		//initialization
		ages[0]=22;
		ages[1]=16;
		ages[2]=25;
		ages[3]=23;
		ages[4]=22;
		
		//repersentation based your reuriements
//		for(int i=0;i<ages.length;i++) {
//			if(ages[i]>18) {
//				System.out.println(ages[i]);
//			}
//			
//			
//			
//		}
		for(int age:ages) {
			if(18<age) {
				System.out.println(age);
			}
		}

	}

}
