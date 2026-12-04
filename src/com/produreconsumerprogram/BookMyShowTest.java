package com.produreconsumerprogram;


class BookMyShow{
	
	int total_tickets=10;
	
	synchronized void bookMyTicket(String name, int tickets){
		
		if(total_tickets>=tickets) {
			System.out.println(tickets +" - Tickets have been Book Sucessfully by : "+ name);
			total_tickets-=tickets;
			System.out.println("the Remaining tickets are avalible : " +total_tickets);
			
			
		}else {
			System.err.println("The tickets are sold out !!");
			System.err.println("The Remaining tickets are avalible :"+total_tickets);
		}
	}

	
	
}

class Customer extends Thread{
	String customerName;
	BookMyShow bms;
	int tickets;
	
	public Customer(String customerName, BookMyShow bms, int tickets) {
		
		this.customerName = customerName;
		this.bms = bms;
		this.tickets = tickets;
	}
	@Override
	public void run() {
	
		bms.bookMyTicket(customerName ,tickets);
		
	}
	
	
	
}


public class BookMyShowTest {
	
	static BookMyShow bms=new BookMyShow();
	
	public static void main(String[] args) {
		
		System.out.println("Welcome to Book My Show !! Have Fun !!");
		
		Customer c1=new Customer("Reema",bms,4);
		c1.start();
		
		Customer c2=new Customer("Anu",bms,4);
		c2.start();
		
		Customer c3=new Customer("Divya",bms,4);
		c3.start();
	
	}

}
