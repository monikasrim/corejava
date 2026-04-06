class A{
	A(){}
	A(int a){
		System.out.println("1 arg A const");
	}
	A(int a,float f){
		System.out.println("2 arg A comst");
	}
}
class B extends A{
int x;
int y;
B(){
	super(10);
	System.out.println("Hi");
}
B(int x){
this(x,20);
}
B(int a,int b){
	super(a,b);
	x=a;
	y=b;
	System.out.println("Hello");

}
 public void Display(){
	System.out.println(x);
	System.out.println(y);
}
}
class C{
	public static void main(String[] args) {
		B b=new B();
		b.Display();
	}
}