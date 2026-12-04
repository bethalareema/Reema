package com.arrays;

public class EvenAndOdd {

	public static void main(String[] args) {
		
		int num[]={10,20,35,40,57,60,70,80,90,100};
		
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==0){
				System.out.println("even :"+num[i]);
			
			}
			else{
			System.out.println("odd :" +num[i]);
			}
		
		}
	}

}
