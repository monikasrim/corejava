class Passenger{
	String name="monika";
}
class Bus{
	Passenger p;
	public void addPassenger(Passenger p){
	this.p=p;
}
}
class BusDriver{
	public static void main(String[] args) {
		Bus b=new Bus();
		b.addPassenger(new Passenger());
		System.out.println("Name of the Passenger:"+b.p.name);
	}
}