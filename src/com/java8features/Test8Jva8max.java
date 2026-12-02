package com.java8features;

interface MaxAndMin{
	
	String findMinAndmax(int a , int b);
}


public class Test8Jva8max {

	public static void main(String[] args) {
		
		MaxAndMin mm= (a ,b)->{
			
			if(a>b) {
				return "Max";
				
			}else {
				return "Min";
			}
			
		};
	
		System.out.println(mm.findMinAndmax(1, 4));
	}

}
