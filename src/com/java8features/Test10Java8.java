package com.java8features;


interface imp9{
	
	void method1();
	void method2();
}

public class Test10Java8 {

	public static void main(String[] args) {
		
//		Anonymouse Inner class implements imp9 interface
		imp9  i=new imp9 () {

			@Override
			public void method1() {
				System.out.println("method1 called");
				
			}

			@Override
			public void method2() {
				System.out.println("method2 called");
				
				
			}
			
			
		};
		
		i.method1();
		i.method2();
		

	}

}
