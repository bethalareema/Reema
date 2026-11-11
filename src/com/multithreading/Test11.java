package com.multithreading;

public class Test11 extends Thread {

	public void run() {
		for (int i = 0; i <= 5; i++) {
			try {
				System.out.println("loading......!");
				Thread.sleep(1000);
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		}
	}

}

class ExampleTest extends Thread {

	public void run() {
		for (int i = 0; i <= 3; i++) {
			try {
				System.out.println("Place Wait.............");
				Thread.sleep(2000);
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		}
	}
}

   class mainmethod {
	public static void main(String[] args) { 
		
		Test11 t1=new Test11();
		t1.start();
		
		ExampleTest et =new ExampleTest();
		et.start();

	}
}
