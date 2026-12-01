package com.java8features;



//Invalid '@FunctionalInterface' annotation; imp is not a functional interface
@FunctionalInterface
interface imp{
	public abstract void method1();
	
}


public class Test1java8 {

	public static void main(String[] args) {
		
		imp i=() -> {
			System.out.println("Method Called");
			
		};
		i.method1();
		

	}

}
