package com.serializationDe;

import java.io.File;

import java.io.FileOutputStream;
import java.io.IOException;

import java.io.ObjectOutputStream;

public class Book {
	int bookId;
	String title;
	String author;
	double price;
	

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		Book b=new Book();
		
		File f1=new File("C:\\Users\\admin\\OneDrive\\Desktop\\java\\reema23.text");
		 FileOutputStream fis=new FileOutputStream(f1);
		 ObjectOutputStream ojis=new ObjectOutputStream(fis);
		 
		 ojis.writeObject(b);
		
		System.out.println("main method ended");
		
		
	}

}
