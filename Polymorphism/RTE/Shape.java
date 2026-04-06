class Shape{
	double radius=34.6d;
	int length=56;
	int breadth=89;
	public void draw(){
		System.out.println("Shape is drawn");
	}
}
class Circle extends Shape{
	public double areaOfCircle(){
		double area=3.14d*radius*radius;
		return area;
	}
	@Override
	public void draw(){
		System.out.println("Circle is drawn");
	}
}
class Rectangle extends Shape{
	public int areaOfRectangle(){
		int area=length*breadth;
		return area;
	}
	@Override
	public void draw(){
	System.out.println("Rectangle is drawn");
}
}
class ShapeMethodOverridding{
	public static void CheckWithShape(Shape s){
		if(s instanceof Circle){
			Circle d=(Circle)s;
			System.out.println("it is a circle:"+d.areaOfCircle());
			d.draw();
		}
		else{
			Rectangle r=(Rectangle)s;
			System.out.println("It is a Rectangle:"+r.areaOfRectangle());
			r.draw();
		}

	}
	public static void main(String[] args) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
		System.out.println("1.circle");
		System.out.println("2.rectangle");
		int ch=sc.nextInt();
		if(ch==1){
		CheckWithShape(new Circle());
	}
	else if(ch==2){
		CheckWithShape(new Rectangle());
	}
	else{
		System.out.println("invalid option");
	}
	}
}