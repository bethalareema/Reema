package com.exceptionhandle;




public class Test1Arithmetic {

	public static void main(String[] args) {
		
     System.out.println("Main method started");
        
     int[]number=new int[5];
     try {
    	 System.out.println("in try");
         number[0]=10;
         number[1]=20;
         number[2]=30;
         number[3]=40;
         number[4]=50;
         number[5]=60;
         
         for(int i=0;i<number.length;i++) {
        	 System.out.println(number[i]);
         }
         
         }catch(Exception r) {
        	 System.out.println("in catch");
        	 r.printStackTrace();
         }
        	 
         

    	 
    	     


		
		
		System.out.println("main method ended");
	}

}
