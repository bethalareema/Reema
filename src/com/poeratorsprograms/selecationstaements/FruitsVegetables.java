package com.poeratorsprograms.selecationstaements;
import java.util.Scanner;

public class FruitsVegetables {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double vegeprice=0;
		double frutprice=0;
		String S=" ";

		do {
		System.out.println("Enter the categorys :");
		String catg=sc.next();
		
		switch(catg){
		
		case "veg":{
			System.out.println("Enter the vegetable Item:");
			String item=sc.next();
			
			switch(item) {
			case"tmt" ->{
				System.out.println("Tomoto per kg =50rs");
				double tmtprice=50.0;
				 vegeprice = vegeprice+50;
			}
			case "pot"->{
				System.out.println("Potato per kg = 40 Rs");
				double potprice=40.0;
				 vegeprice=vegeprice+potprice;
			}

			case "oni" -> {
			System.out.println("Onion per kg = 35 Rs");
			double oniprice=35.0;
			 vegeprice=vegeprice+oniprice;
			}

			case "car" ->{
				System.out.println("Carrot per kg = 60 Rs");
				double carprice=60.0;
				 vegeprice=vegeprice+carprice;
			}

			case "cab" ->{
				System.out.println("Cabbage per kg = 30 Rs");
				double cabprice=30.0;
				 vegeprice=vegeprice+cabprice;
				
			}

			case "cau" ->{
				System.out.println("Cauliflower per kg = 45 Rs");
				double cauprice=54.0;
				 vegeprice=vegeprice+cauprice;
			}

			case "bea" ->{
				System.out.println("Beans per kg = 80 Rs");
				double beaprice=80.0;
				 vegeprice=vegeprice+beaprice;
			}

			case "bri" ->{
				System.out.println("Brinjal per kg = 50 Rs");
				double briprice=50.0;
				 vegeprice=vegeprice+briprice;
			}

			case "chi" ->{
				System.out.println("Chilli per kg = 100 Rs");
				double chiprice=100.0;
				 vegeprice=vegeprice+chiprice;
			}

			case "lad" -> {
				System.out.println("Lady's Finger per kg = 60 Rs");
				double iadprice=60.0;
				 vegeprice=vegeprice+iadprice;
			}

			default -> 
				System.out.println("Vegetable not available");
				
			
			}
		  
	}
		case"fruit":{
			System.out.println("Enter the Fruit Item :");
			String item=sc.next();
			
			switch(item) {
			case "orn"->{
				System.out.println("Orange per kg is 100rs ");
				double ornprice=100.0;
				 frutprice=frutprice+ornprice;
			}
			case"mng"->{
			System.out.println("Mongo per kg is 120rs ");
			    double mngprice=120.0;
			    frutprice=frutprice+mngprice;
			}
			
			case "app" -> {
				System.out.println("Apple per kg is 180 Rs");
				double appprice=180.0;
				 frutprice=frutprice+appprice;
			}
			case "ban" -> {
				System.out.println("Banana per dozen is 60 Rs");
				double banprice=60.0;
				 frutprice=frutprice+banprice;
			}
			case "grp" ->{
				System.out.println("Grapes per kg is 90 Rs");
				double grpprice=90.0;
				 frutprice=frutprice+grpprice;
			}
			case "wat" ->{
				System.out.println("Watermelon per kg is 30 Rs");
				double watprice=30.0;
				 frutprice=frutprice+watprice;
			}
			case "pap" -> {
				System.out.println("Papaya per kg is 50 Rs");
				double papprice=50.0;
				 frutprice=frutprice+papprice;
			}
			case "pin" ->{
				System.out.println("Pineapple per piece is 80 Rs");
				double pinprice=80.0;
				 frutprice=frutprice+pinprice;
			}
			case "gua" -> {
				System.out.println("Guava per kg is 70 Rs");
				double guaprice=70.0;
				 frutprice=frutprice+guaprice;
			}
			case "pom" ->{
				System.out.println("Pomegranate per kg is 200 Rs");
				double pomprice=200.0;
				 frutprice=frutprice+pomprice;
			}
			case "str" ->{
				System.out.println("Strawberry per box is 150 Rs");
				double strprice=150.0;
				 frutprice=frutprice+strprice;
			}
			default -> System.out.println("Fruit not available");
			}
			
		}System.out.println("Be contiun the dats ");
		S=sc.next();

		 }
		
		
		}while(S.equalsIgnoreCase("s"));
		System.out.println("Exist....");
		
		System.out.println("Toral veg Price is :"+vegeprice);
		System.out.println("Toral fru Price is :"+frutprice);
//		System.out.println("grand Total ="+total);
		System.out.println("Grand Total = " + (vegeprice + frutprice));
		
		
		
	}
	}


