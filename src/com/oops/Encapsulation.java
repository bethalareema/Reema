package com.oops;

public class Encapsulation {

	public static void main(String[] args) {
		
		BankAccountEn  e=new BankAccountEn ();
		
		e.setAccountNumber(2344556);
		e.setHolderName("Reema");
		e.setBalance(5000);
		
		System.out.println("Account Number :"+ e.getAccountNumber());
		System.out.println("Holder Name :"+e.getHolderName());
		System.out.println("Balance :"+e.getBalance());
		
		e.deposit(5000);
		e.withdraw(4000);
		 
	}

}
