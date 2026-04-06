class Company{
	private String companyname;
	private String comploc;
	public String getCompanyName(){
		return companyname;
	}
	public String getCompLoc(){
		return comploc;
	}
	Company(){}
	Company(String companyname,String comploc){
        this.companyname=companyname;
        this.comploc=comploc;
	}
}
class Employee extends Company{
	private String empdesignation;
	public String getEmpDesignation(){
		return empdesignation;
	}
		Employee(){}
		Employee(String companyname,String comploc,String empdesignation){
		super(companyname,comploc);
		this.empdesignation=empdesignation;
		
	}

}
class Developer extends Employee{
	private double hike;
	public double getHike(){
		return hike;
	}
	Developer(){}
	Developer(String companyname,String comploc,String empdesignation,double hike){
		super(companyname,comploc,empdesignation);
		this.hike=hike;
	}
	
}
class Tester extends Employee{
	private double hike;
	public double getHike(){
		return hike;
	}
		Tester(){}
		Tester(String companyname,String comploc,String empdesignation,double hike){
			super(companyname,comploc,empdesignation);
			this.hike=hike;
		}

} 

class SeniorDeveloper extends Developer{
	String name;
	long phno;
	double salary;
	SeniorDeveloper(){}
	SeniorDeveloper(String companyname,String comploc,String empdesignation,double hike,String name,long phno,double salary){
		super(companyname,comploc,empdesignation,hike);
		this.name=name;
		this.phno=phno;
		this.salary=salary;
	}
	public void display(){
	System.out.println("companyname:"+getCompanyName());
	System.out.println("comploc:"+getCompLoc());
	System.out.println("empdesignation:"+getEmpDesignation());
	System.out.println("hike:"+getHike());
	System.out.println("name:"+name);
	System.out.println("phno:"+phno);
	System.out.println("salary:"+salary);
}
}
class JuniorDeveloper extends Developer{
	String name;
	long phno;
	double salary; 
	JuniorDeveloper(){}
	JuniorDeveloper(String companyname,String comploc,String empdesignation,double hike,String name,long phno,double salary){
		super(companyname,comploc,empdesignation,hike);
		this.name=name;
		this.phno=phno;
		this.salary=salary;
	}
	public void display(){
	System.out.println("companyname:"+getCompanyName());
	System.out.println("comploc:"+getCompLoc());
	System.out.println("empdesignation:"+getEmpDesignation());
	System.out.println("hike:"+getHike());
	System.out.println("name:"+name);
	System.out.println("phno:"+phno);
	System.out.println("salary:"+salary);
}
}
class SeniorTester extends Tester{
	String name;
	long phno;
	double salary;
	SeniorTester(){}
	SeniorTester(String companyname,String comploc,String empdesignation,double hike,String name,long phno,double salary){
		super(companyname,comploc,empdesignation,hike);
		this.name=name;
		this.phno=phno;
		this.salary=salary;
	}
	public void display(){
	System.out.println("companyname:"+getCompanyName());
	System.out.println("comploc:"+getCompLoc());
	System.out.println("empdesignation:"+getEmpDesignation());
	System.out.println("hike:"+getHike());
	System.out.println("name:"+name);
	System.out.println("phno:"+phno);
	System.out.println("salary:"+salary);
}
}
class JuniorTester extends Tester{
	String name;
	long phno;
	double salary;
	JuniorTester(){}
	JuniorTester(String companyname,String comploc,String empdesignation,double hike,String name,long phno,double salary){
		super(companyname,comploc,empdesignation,hike);
		this.name=name;
		this.phno=phno;
		this.salary=salary;
}
public void display(){
	System.out.println("companyname:"+getCompanyName());
	System.out.println("comploc:"+getCompLoc());
	System.out.println("empdesignation:"+getEmpDesignation());
	System.out.println("hike:"+getHike());
	System.out.println("name:"+name);
	System.out.println("phno:"+phno);
	System.out.println("salary:"+salary);
}
}
class Manager extends Employee{
	String name;
	long phno;
	double salary;
	Manager(){}
	Manager(String companyname,String comploc,String empdesignation,String name,long phno,double salary){
		super(companyname,comploc,empdesignation);
		this.name=name;
		this.phno=phno;
		this.salary=salary;

	}
	public void display(){
		System.out.println("companyname:"+getCompanyName());
		System.out.println("comploc:"+getCompLoc());
		System.out.println("empdesignation:"+getEmpDesignation());
		System.out.println("name:"+name);
		System.out.println("phno:"+phno);
		System.out.println("salary:"+salary);
	}
}
class CompanyDetails{
	public static void main(String[] args) {
		Manager m=new Manager("TCS","coimbatore","developer","monika",876543210l,34000.6d);
		m.display();
		SeniorDeveloper s=new SeniorDeveloper("TCS","chennai","developer",98.5d,"nivip",9876543321l,36000.6d);
		s.display();
		JuniorDeveloper j=new JuniorDeveloper("Cts","coimbatore","juniordeveloper",78.5d,"madheswaran",986443210l,65000.6d);
		j.display();
		SeniorTester s1=new SeniorTester("TCS","chennai","developer",98.5d,"nivip",9876543321l,36000.6d);
		s1.display();
		JuniorTester j1=new JuniorTester("Cts","coimbatore","juniordeveloper",78.5d,"madheswaran",986443210l,65000.6d);
		j1.display();
	}
}