class Engine{
	int model=2067;
	double price=345679d;
}
class Car{
	Engine e=new Engine();
}
class CarDriver{
	public static void main(String[] args) {
		Car c=new Car();
		System.out.println("price:"+c.e.price);
		System.out.println("Model:"+c.e.model);
	}
}