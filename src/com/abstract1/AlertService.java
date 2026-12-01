package com.abstract1;

public class AlertService implements EmailNotification,SmsNotification{

	@Override
	public void send() {
		
		EmailNotification.super.send();
        SmsNotification.super.send();
		
		
	}

}
