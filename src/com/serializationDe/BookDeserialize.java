package com.serializationDe;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class BookDeserialize {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		System.out.println("main method started");
		
		
		File f1=new File("C:\\Users\\admin\\OneDrive\\Desktop\\java\\reema23.text");
		FileInputStream fis=new FileInputStream(f1);
		 ObjectInputStream ojis=new ObjectInputStream(fis);
		 
		Book b=(Book) ojis.readObject();
		System.out.println(b.bookId);
		System.out.println(b.bookId);
		System.out.println(b.bookId);
		
		
		System.out.println("main method ended");
		

	}

}
