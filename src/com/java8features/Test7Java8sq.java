package com.java8features;

interface square{
	
	int caluc(int n);
}


public class Test7Java8sq {

	public static void main(String[] args) {
		
		square s= (int n) ->{
			
		int	c=n*n;
			return c;
		};
		
		System.out.println(s.caluc(10) + " : square");

	}

}
