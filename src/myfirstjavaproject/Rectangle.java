package myfirstjavaproject;

public class Rectangle {
	

	public static void main(String[] args) {
		
		Rectangle r=new Rectangle();
		 r.calculateArea();
		
	}
	void calculateArea() {
		int length=30;
		int breadth=40;
		int area=2*(length+breadth);
		System.out.println(area);
		
	 
		
		
	}

}
