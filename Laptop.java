class Laptop{
	String ram;
	int id;
	int price;
	String colour;
	String processor;

Laptop(String ram,int id,int price,String colour,String processor)
{
this(ram,id,price,colour);
this.processor=processor;

}
Laptop(String ram,int id,int price,String colour)
{
this(ram,id,price);
this.colour=colour;

}
Laptop(String ram,int id,int price)
{
this(ram,id);
this.price=price;

}
Laptop(String ram,int id)
{
this(ram);
this.id=id;
}
Laptop(String ram)
{
	this();
this.ram=ram;
}
Laptop( )
{

}
public void Displaydetails(){
	System.out.println("\t\t\t\tram:"+ram);
	System.out.println("\t\t\t\tprice:"+price);
	System.out.println("\t\t\t\tid:"+id);
	System.out.println("\t\t\t\tcolour:"+colour);
	System.out.println("\t\t\t\tprocessor:"+processor);
}
}
class Main{
public static void main(String[] args) {
	Laptop l1=new Laptop("123GB",123,123456,"Black","i5");
	Laptop l2=new Laptop("125GB",321,789065,"White");
	Laptop l3=new Laptop("158GB",987,123456);
	Laptop l4=new Laptop("123GB",123);
	Laptop l5=new Laptop("123GB");
	Laptop l6=new Laptop();
	l1.Displaydetails();
	l2.Displaydetails();
	l3.Displaydetails();
	l4.Displaydetails();
	l5.Displaydetails();
	l6.Displaydetails();

}
}