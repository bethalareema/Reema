package construcoter;

public class Car {
	String carnumber;
	String carname;
	String carcolor;
	double carprice;
	String carbrand;
	
	Car(){
		System.out.println("No arg construcoter!");
		carnumber="Ap39AB1234";
		carname ="Hyundai20";
		carcolor="SkyBlue";
		carprice=12.5;
		carbrand="Hyundai";
	}
	Car(String carnumber,String carname,String carcolor,String carbrand){
		this.carnumber=carnumber;
		
	}

	public Car(String carnumber, String carname) {
		super();
		this.carnumber = carnumber;
		this.carname = carname;
	}
	public Car(String carnumber, String carname, String carcolor) {
		//super();
		this.carnumber = carnumber;
		this.carname = carname;
		this.carcolor = carcolor;
	}
	
	public Car(String carnumber, String carname, String carcolor, double carprice, String carbrand) {
		super();
		this.carnumber = carnumber;
		this.carname = carname;
		this.carcolor = carcolor;
		this.carprice = carprice;
		this.carbrand = carbrand;
	}
	public static void main(String[] args) {
		System.out.println("Main maethod Strated!");
		Car c=new Car();
		c.show();
		
	}
	void show() {
		
		System.out.println("Enter your Car Name :"+carname);
		System.out.println("Enter your Car Number :"+carnumber);
		System.out.println("Enter your Car Color :"+carcolor);
		System.out.println("Enter your Car price :"+carprice);
		System.out.println("Enter your Car Brand :"+carbrand);


	}

}