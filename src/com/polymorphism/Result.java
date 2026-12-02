package com.polymorphism;

import java.util.Scanner;

public class Result {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name :");
		String name = sc.nextLine();
		System.out.println("Enter the markes :");
		int markes = sc.nextInt();
		System.out.println("Enter the choice :");
		sc.nextLine();
		int choice = sc.nextInt();
		Student s;

		switch (choice) {
		case 1: {
			s = new EngineerStudent();
			s.calculateGrade(markes);
		}
			break;

		case 2: {
			s = new MedicalStudent();
			s.calculateGrade(markes);
		}
			break;

		case 3: {
			s = new ManagementStudent();
			s.calculateGrade(markes);
		}
			break;

		default:
			System.out.println("Invalid choice");

		}

	}

}
