package com.oops;

public class CartItems {

	public static void main(String[] args) {
		
		ShoppingCart sc=new ShoppingCart();
		
		
		
		sc.addItem(500);
		sc.addItem(500);
		sc.removeItem(100);
		sc.getTotal();
		
		System.out.println("Cart Items :"+sc.getCartItems());
		System.out.println("Total Amount :"+ sc.getTotalAmount());
		
		

	}

}
