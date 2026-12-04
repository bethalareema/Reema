package com.poeratorsprograms;

import java.util.Scanner;
public class EmployeeBonus {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employee bonus:");
		int bonus=sc.nextInt();
		
		String result=(bonus>=5)?"true":"fail";
		System.out.println("Employees Bonus Status ");
		System.out.println(result);
		
	}

}
