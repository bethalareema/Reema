package com.java8features;


interface imp3{
	
	int sum(int n);
}



public class Test3java8 {

	public static void main(String[] args) {
		
//		imp3 i = n -> n+n ;
//				System.out.println(i.sum(100));
//				
				imp3 i= n-> {
				return n+n;
				};
				System.out.println(i.sum(500));
		
	}

}
