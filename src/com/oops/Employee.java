package com.oops;

public class Employee {
	
	private int eid;
	private String ename;
	private double salary;
	private String password;
	
	
	 public void setEid(int Eid){
		this.eid=Eid;
	}
	 public void setEname(String Ename){
			this.ename=Ename;
		}
	 public void setSlary(double salary){
			this.salary=salary;
	  }
	 public void setPassword(String password){
			this.password=password;
		}
	  
	  
	 public int getEid() {
		  return eid;
	  }
	   public String getEname() {
		  return ename;
	  }
	   public double getSalary() {
		  return salary;
	  }
	   public  String getPassword() {
		  return password;
	  }




}
