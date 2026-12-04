package construcoter;

public class BanckAccount {
	String accountHolder;
	int accountnumber;
	double balance;
	
	BanckAccount(){
		this("unknowe");
	
	}
	BanckAccount(String accountHolder) {
		this(accountHolder,1627839);
		
	}
	BanckAccount(String accountHolder,int accountnumber){
		this(accountHolder,accountnumber,3000000.0);
		
	}
	BanckAccount(String accountHolder,int accountnumber,double balance){
		
		this.accountHolder=accountHolder;
		this.accountnumber=accountnumber;
		this.balance=balance;
		
	}
	void disply() {
		System.out.println("...............................");
		System.out.println("Account Holder:"+accountHolder);
		System.out.println("Account Number:"+accountnumber);
		System.out.println("Account balance:"+balance);
	}

	public static void main(String[] args) {
		BanckAccount b=new BanckAccount("Unknowe",0,00.);
		b.disply();
		
		BanckAccount b1=new BanckAccount("Reema",0,00.0);
		b1.disply();
		
		BanckAccount b2=new BanckAccount("Reema",5697070,00.0);
		b2.disply();
		
		BanckAccount b3=new BanckAccount("Reema",5697070,00.0);
		b3.disply();
		
		
	}

}
