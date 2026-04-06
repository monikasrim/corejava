class S{
	int x;
	int y;
	S(){}
	S(int x,int y){
	this.x=x;
	this.y=y;
	}
}
class M extends S{
	int a;
	int b;
	M(){}
	M(int a,int b,int x,int y){
		super(x,y);
		this.a=a;
		this.b=b;
	}
}
class D extends M{
	int c;
	int d;
	D(){}
	D(int c,int d,int x,int y,int a,int b){
super(x,y,a,b);
this.c=c;
this.d=d;
	}
	public void display(){
		System.out.println("x:"+x);
		System.out.println("y:"+y);
		System.out.println("a:"+a);
		System.out.println("b:"+b);
		System.out.println("c:"+c);
		System.out.println("d:"+d);
	}
}
class DisplayM{
	public static void main(String[] args) {
		D d1=new D(20,30,87,67,56,13);
		d1.display();
	}
}
