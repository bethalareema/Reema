package com.exceptionhandle;



import com.mysql.cj.protocol.Resultset;

public class TestClassNot {

	public static void main(String[] args) throws ClassNotFoundException {
		
		System.out.println("Main method stared");
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver class loaded into primary location");
		
		
//		establish the connection  bettween jdbbc and mysql 
		connection con=DirverManger.getConnction("jdbc:mysql://Localhost:3306/reema","root","root");
		
		
//		create a staement object
		
		Statment stmt =con.createStatement();
		
//		
		String sql="select*from emp;";
		Resultset sr=stmt.executeQuary();
		
		
		
	}

}
