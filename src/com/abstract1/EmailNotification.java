package com.abstract1;

public interface EmailNotification {
	
	public default void send() {
		System.out.println("Sending the Email Notifications !!");
		
	}

}
