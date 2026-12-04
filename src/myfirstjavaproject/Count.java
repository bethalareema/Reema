package myfirstjavaproject;

public class Count {
    static int count=0;
	{
		count ++;
	}
	
	public static void main(String[] args) {
		
		System.out.println(count);
		Count c1=new Count();
		Count c2=new Count();
		Count c3=new Count();
		Count c4=new Count();
		Count c5=new Count();
		System.out.println(count);
		

	}

}
