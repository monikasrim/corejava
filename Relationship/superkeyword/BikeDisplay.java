class Bike{
	private double cc;
	private String name;
	public double getCC(){
		return cc;
	}
	public String getName(){
		return name;
	}
	Bike(){}
	Bike(double cc,String name){
		this.cc=cc;
		this.name=name;
	}
}
class Tvs extends Bike{
	int model;
	double price;
	Tvs(){}
	Tvs(double cc,String name,int model,double price){
super(cc,name);
this.model=model;
this.price=price;
	}
	public void display(){
		System.out.println("CC:"+getCC());
		System.out.println("Name:"+getName());
		System.out.println("model:"+model);
		System.out.println("price:"+price);
	}
}
class Splender extends Bike{
	int model;
	double price;
	Splender(){}
	Splender(double cc,String name,int model,double price){
super(cc,name);
this.model=model;
this.price=price;
	}
	public void display(){
		System.out.println("CC:"+getCC());
		System.out.println("Name:"+getName());
		System.out.println("model:"+model);
		System.out.println("price:"+price);
	}
}
class BikeDisplay{
	public static void main(String[] args) {
		Tvs t=new Tvs(23.5d,"royal enfield",2020,1234567.5d);
		t.display();
		Splender s=new Splender(123.4d,"duke",2023,200000.5d);
		s.display();

	}
}