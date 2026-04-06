class Parent{
	int b;
	double d;
	Parent(){}
	Parent(int b,double d){
	// this.b=b;
	// this.d=d;
	}
}
class Child extends Parent{
	String sh;
	float f;
	double dh;
	Child(){}
	Child(String sh,float f,double dh,int b,double d){
		this.sh=sh;
		this.f=f;
		this.dh=dh;
		super.b=b;
		super.d=d;
	}
	public void display(){
		System.out.println("String:"+sh);
		System.out.println("float:"+f);
		System.out.println("double:"+dh);
		System.out.println("int:"+b);
		System.out.println("double:"+d);

	}
}
class ChildParentDisplay{
	public static void main(String[] args) {
		Child ch=new Child("monika",23.5f,56.7d,456,56.8d);
		ch.display();
	}
}