package myfirstjavaproject;

public class Debug {
	
	

	public static void main(String[] args) {
		Debug d2=new Debug();
		d2.Reema2();
		System.out.println("main method");
	}
	static void Reema1() {
		Debug d2=new Debug();
		d2.Reema2();
		System.out.println("method1");
	}
	void Reema2() {
		Reema1();
		System.out.println("method2");
	}
	static void Reema3() {
		System.out.println("method3");
	}
	void Reema4() {
		System.out.println("method4");
	}
	void Reema5() {
		System.out.println("method5");
	}

}
