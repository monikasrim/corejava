abstract class Shape{
	String colour;
	Shape(){

	}
	Shape(String colour){
		this.colour=colour;
	}
	abstract public double CalArea();
	 
	public void displayInfo(){
		System.out.println("colour:"+colour);
	}
}
class Circle extends Shape{
	double radius;
	Circle(){}
	Circle(String colour,double radius){
		super(colour);
		this.radius=radius;
	}
	@Override
	public double CalArea(){
		double area=3.14d*radius*radius;
		return area;
	}

}
class Triangle extends Shape{
	int base;
	int height;
	Triangle(){}
	Triangle(String colour,int base,int height){
		super(colour);
		this.base=base;
		this.height=height;
	}
	public double CalArea(){
		double area=0.5*base*height;
		return area;
	}

}
class Rectangle extends Shape{

	int length;
	int breadth;
	Rectangle(){}
	Rectangle(String colour,int length,int breadth){
super(colour);
this.length=length;
this.breadth=breadth;
	}
	public double CalArea(){
		int area=length*breadth;
		return area;
	}
}
class ShapeMain{
	public static void main(String[] args) {
		Circle c=new Circle("red",34.8d);
		System.out.println("Circle:"+c.CalArea());
		c.displayInfo();

	}
}