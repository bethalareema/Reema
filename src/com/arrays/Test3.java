package com.arrays;

public class Test3 {

	public static void main(String[] args) {
		
		int markes[]= {23,34,45,67,58,34};
		int total_markes=0;
		int avg=0;
		
		for(int i=0;i<markes.length;i++) {
			total_markes=total_markes +markes[i];
			avg=total_markes/markes.length;
		}
		System.out.println("Totala markes of Student :"+total_markes);
		System.out.println("Averge markes :"+avg);
	}

}
