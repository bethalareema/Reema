package com.oops;

public class Bick {

	public static void main(String[] args) {
		
		Employee emp=new Employee();
		
		emp.setEid(101);
		emp.setEname("Reema");
		emp.setSlary(30000);
		emp.setPassword("Reema123");
		
		System.out.println(emp.getEid());
		System.out.println(emp.getEname());
		System.out.println(emp.getSalary());
		System.out.println(emp.getPassword());
		
	}

}
