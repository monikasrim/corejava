class Company{
	double basesalary;
	Company(){}
	Company(double basesalary){
	this.basesalary=basesalary;
}
	public double CalculateSalary(){
		return basesalary;
	}
}
class Employee extends Company{
	
	int noofhoursworked;
	Employee(int noofhoursworked,double basesalary){
		super(basesalary);
	this.noofhoursworked=noofhoursworked;
	}
	@Override
	public double CalculateSalary(){
   		double perhoursalary=super.CalculateSalary()/252;
		double actualsalary=perhoursalary*noofhoursworked;
		return actualsalary;

	}
}
class Manager extends Company{
	double bonus;
	Manager(){}
	Manager(double basesalary,double bonus){
		super(basesalary);
		this.bonus=bonus;
	}
	@Override
	public double CalculateSalary(){
		double actualsalary=bonus+super.CalculateSalary();
		return actualsalary;
	}
}
class CompanyMain{
	public static void main(String[]args) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
		System.out.println("1.employee");
		System.out.println("2.manager");
		int ch=sc.nextInt();
		if(ch==1)
		{
		System.out.println("enter the number of hour worked for employee:");
		int noofhoursworked=sc.nextInt();
		System.out.println("enter the base salary:");
		double basesalary=sc.nextDouble();
		Employee e= new Employee(noofhoursworked,basesalary);
		System.out.println("salary:"+e.CalculateSalary());
		}
		else if(ch==2){
		System.out.println("enter the bonus:");
		double bonus=sc.nextDouble();
		System.out.println("enter the base salary:");
		double basesalary=sc.nextDouble();
		Manager m=new Manager(basesalary,bonus);
		System.out.println("Salary is:"+m.CalculateSalary());
		}
		else{
			System.out.println("invalid option");
		}
	}
}
