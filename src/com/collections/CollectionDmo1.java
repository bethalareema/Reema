package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDmo1 {

	public static void main(String[] args) {
		
//		Collection is a raw type.
//		References to generic type Collection<E>
//		should be parameterized
		Collection<Integer> c=new ArrayList<Integer>();
		
		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		c.add(50);
		c.add(60);
		
		System.out.println(c);
		
		Collection<String> names=new ArrayList<>();
		
		names.add("Reeam");
		names.add("mary");
		names.add("prize");
		names.add("yohoun");
		System.out.println(names);
		

	}

}
