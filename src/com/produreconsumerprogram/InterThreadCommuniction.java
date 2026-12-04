package com.produreconsumerprogram;


class Resourc{
	
	int i=0;
	boolean status =false;
	
	synchronized void put(int i) throws InterruptedException {
		
		while(status) {
			wait();
		}
		
		this.i=i;
		System.out.println("Put :"+i);
		status=true;
		notify();
	}
	
	
	synchronized void get() throws InterruptedException {
		
		while(!status) {
			wait();
		}
		System.out.println("Get :"+i);
		status=false;
		notify();
	}
}
class Producer implements Runnable{
	
	Resourc r;
	public Producer(Resourc r){
		
		this.r=r;
		Thread t=new Thread(this, "Producer");
		t.start();
		
	}
	

	@Override
	public void run() {
		int i=0;
		while(true) {
			
			try {
				r.put(i++);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		
	}
	
}
class Consumer implements Runnable{
	
	Resourc r;
	public Consumer(Resourc r){
		this.r=r;
		Thread t=new Thread(this, "Consumer");
		t.start();
		
	}

	@Override
	public void run() {
		
		while(true) {
			
			try {
				r.get();
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	
		
	}
	
}

public class InterThreadCommuniction {

	public static void main(String[] args) {
		
		Resourc r =new Resourc();
		Producer p=new Producer(r);
		Consumer c=new Consumer(r);
		
		

	}

}
