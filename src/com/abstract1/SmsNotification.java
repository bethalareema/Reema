package com.abstract1;

public interface SmsNotification {
	
    public default void send() {
    	System.out.println("Sending the SMS Notification !!");
		
	}

}
