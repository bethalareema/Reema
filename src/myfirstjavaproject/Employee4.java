package myfirstjavaproject;

public class Employee4 {

		int employeeno=101;
		String employeename="Reema";
		double salary=5000.0;
		String hitedate="04-jul-2026";
		double exprience=2.5;
		
		Employee4(){
			double annualsalary=salary+12;
			double annualbonus = annualsalary*10/100;
			double totalearning = annualsalary+annualbonus;
			
			System.out.println("Employee details");
			System.out.println("Employee no :"+ employeeno);
			System.out.println("Employee name :"+employeename);
			System.out.println("Salary :"+ salary);
			System.out.println("Hitedate :"+ hitedate);
			System.out.println("Exprience :"+ exprience + "yeras");
			System.out.println("Annual salary :"+ annualsalary);
			System.out.println("Annua bonus :"+ annualbonus);
			System.out.println("Total earnigs :"+ totalearning);
			
		}

		public static void main(String[] args) {
			
		}

	}
