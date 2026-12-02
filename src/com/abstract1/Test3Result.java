package com.abstract1;

public class Test3Result {

	public static void main(String[] args) {
System.out.println("main method Started");
		
		Payment c=new CreditCrad();
		c.pay(100);
		Payment u=new Upi();
		u.pay(300);
		
		Payment n=new NetBanking();
		n.pay(500);
		
		
	}

}
