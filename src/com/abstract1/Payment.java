package com.abstract1;

public abstract class Payment {
	
	double amount;
	double tranactionFee;
	
	public abstract void  pay(double amount);
	
	 void display() {
		 System.out.println("Tranaction Fee :"+tranactionFee);
		 System.out.println("................................");
		 System.out.println("Total Amount Fee :"+amount);
		
		 System.out.println("Payment Successful");
	 }
	
}

class CreditCrad extends Payment{

	@Override
	public void pay(double amount) {
		this.amount=amount;
		tranactionFee=amount*2/100;
		display();
	}
	
}

class Upi extends Payment{

	@Override
	public void pay(double amount) {
		this.amount=amount;
		tranactionFee=0;
		display();
	}
	
}

class NetBanking extends Payment{

	@Override
	public void pay(double amount) {
		this.amount=amount;
		tranactionFee=10;
		display();
	}
	
}


