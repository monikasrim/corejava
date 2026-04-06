class Battery{
	private int model;
	private double price; 
	Battery(){

	}
	Battery(int model,double price){
		this.model=model;
		this.price=price;
	}
public int getModel(){
	return model;
}
public double getPrice()
{
	return price;
}
}
class Mobile{
	Battery b;
	Mobile(int model,double price)
	{
		b=new Battery(model,price);
	}
}
class BatteryDetails{
	public static void main(String[] args) {
		int model=2020;
		double price=2345677d;
		Mobile m=new Mobile(model,price);
		System.out.println(m.b.getModel());
		System.out.println(m.b.getPrice());
		
	}
}