package myfirstjavaproject;

public class Employee2{
	int employeeno;
	String employeename;
	double salary=5000.0;
	String hitedate;
	double exprience;
	 double annualsalary;
	double annualbonus;
	double totalearnigs=66000.0;

	public static void main(String[] args) {
		
		Employee2 e =new Employee2();
		e.employeeno=101;
		e.employeename="Reema";
		e.salary=5000.0;
		e.hitedate="04-jul-2026";
		e.exprience=2.5;
		e.annualsalary=60000.0;
		e.annualbonus=6000.0;
		e.totalearnigs=66000.0;
		System.out.println(".........Employee details..........");
		System.out.println("Employee no :"+ e.employeeno);
		System.out.println("Employee name :"+ e.employeename);
		System.out.println("Salary :"+ e.salary);
		System.out.println("Hitedate :"+ e.hitedate);
		System.out.println("Exprience :"+ e.exprience + "yeras");
		System.out.println("Annual salary :"+ e.annualsalary);
		System.out.println("Annua bonus :"+ e.annualbonus);
		System.out.println("Total earnigs :"+ e.totalearnigs);
	
	}

}
