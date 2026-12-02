package com.java8features;

import java.util.function.Predicate;

public class Test12Java8arra {

	public static void main(String[] args) {
		
		String names[]= {"Reema","Mary","Prize","Reena","varu","nanna"};	
		
		Predicate<String>p1=(s)->s.contains("R");
		Predicate<String>p2=(s)->s.contains("n");
		Predicate<String>p3=(s)->s.length()>5;
		Predicate<String>p4=p1.and (p2).or(p3);
		
		for(String name:names) {
			if(p4.test(name)) {
				System.out.println(name);
			}
		}
		
	}

}
