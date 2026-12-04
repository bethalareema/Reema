package com.java8features;

import java.util.Arrays;
import java.util.List;



public class SquaerNumbersList {

	public static void main(String[] args) {


	List<Integer> n1= Arrays.asList(4,5,8,9,3);
	
	
	n1.forEach(n  ->{
		System.out.println("Square Numbers :"+n*n);
	});

	}

}
