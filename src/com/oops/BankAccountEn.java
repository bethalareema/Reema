package com.oops;

public class BankAccountEn {
	
	private int accountNumber;
	private String holderName;
	private double balance;
	
	
	void deposit(double amount) {
		balance=balance+amount;
		System.out.println("Deposit :"+ balance);
	}
	
	void withdraw(double amount) {
//		if(amount>0&& amount<=balance) {
//			
//		}
		balance=balance-amount;
		System.out.println("withdraw :"+amount);
	}
	
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber= accountNumber;
	}
	public void setHolderName(String holderNmae) {
		this.holderName=holderNmae;
	}
	public void setBalance(double balance) {
		this.balance= balance;
	}
	
	
	public int getAccountNumber() {
		return accountNumber;
	}
	public String getHolderName() {
		return holderName;
	}
	public double getBalance() {
		return balance;
	}

}
