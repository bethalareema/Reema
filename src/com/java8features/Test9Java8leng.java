package com.java8features;

interface imp7{
	
	int length(String s);
}


public class Test9Java8leng {

	public static void main(String[] args) {
		
		imp7 i =(s)->{
			
			return s.length();
			
		};
		

		System.out.println(i.length("m"));
	}

}
