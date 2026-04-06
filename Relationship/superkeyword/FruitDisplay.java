class Fruit{
	String origin;
	Fruit(){}
	Fruit(String origin){
		this.origin=origin;
	}
}
class Apple extends Fruit{
	String taste;
	double price;
	Apple(){}
	Apple(String origin,String taste,double price)
	{
		super(origin);
		this.taste=taste;
		this.price=price;
	}
	public void display(){
		System.out.println("origin:"+origin);
		System.out.println("taste:"+taste);
		System.out.println("price:"+price);
	}
}
class Mango extends Fruit{
	String taste;
	double price;
	Mango(){}
	Mango(String origin,String taste,double price){
		super(origin);
		this.taste=taste;
		this.price=price;
	}
	public void display(){
		System.out.println("origin:"+origin);
		System.out.println("taste:"+taste);
		System.out.println("price:"+price);
	}
}
class FruitDisplay{
	public static void main(String[] args) {
		Apple a=new Apple("India","sour",23.7d);
		a.display();
		Mango m=new Mango("Tamilnadu","sweet",45.8d);
		m.display();
	}
}
