package myfirstjavaproject;

public class BankAccount {
	
	void displayAccount(){
		int AccountNumber=9765437;
		String AccountHoldername="Reema";
		String Accountype="Savings";
		int salary=50000;
		System.out.println("Account details");
		System.out.println("....................");
		System.out.println("Account Number:"+ AccountNumber);
		System.out.println("Account holder Name :"+AccountHoldername);
		System.out.println("Account type:"+Accountype);
		System.out.println("Salary:"+salary);
		
	
	}

	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		b.displayAccount();
		
		
	}

}
