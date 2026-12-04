package construcoter;

public class Employee {
	int empid;
	String empName;
	double salary;
	
	
	
	
	
	public Employee(int empid, String empName, int salary) {
		this.empid=empid;
		this.empName=empName;
		this.salary=salary;
		
	}

	
	Employee(Employee e1,String empName,double salary){
		this.empid=e1.empid;
		this.empName=empName;
		this.salary=salary;
		
		
	}
	
	void disply() {
		
		System.out.println("...........................");
		System.out.println("Employee id :"+empid);
		System.out.println("Employee Name :"+empName);
		System.out.println("Employee salary :"+salary);
		
	}
	void incrementSalary(double amount){
		salary=salary+amount;
		System.out.println("increse salary :"+salary);
	}
	

	public static void main(String[] args) {
		
		Employee e1=new Employee(513,"Reema",30000);
		e1.disply();
		
		Employee e2=new Employee(e1,"mary",10000);
		e2.disply();
		
		e2.incrementSalary(e1.salary);

	}

}
