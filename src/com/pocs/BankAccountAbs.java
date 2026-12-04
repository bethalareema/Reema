package com.pocs;

public abstract class BankAccountAbs implements BankAccount {
   
	
//	instance variable
	int a=10;
	
//	static variable
	static String name ="Vcbe";
	
	
//	constructor
	BankAccountAbs(){
		System.out.println("no args constructor called ");
	}
	
	
//	concrete method
	void wlecome() {
		System.out.println("wlecome to vcube banking ");
	}
	
	
//	abstarct method from abstract
    abstract void hello();
	
    
//    override method from interface
	@Override
	public void depositi(double amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void checkBalance() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void welcome() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void loanInfo() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void loanROI() {
		// TODO Auto-generated method stub
		
	}


}
