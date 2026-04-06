class Parent{
	int a=20;
	public void m1(){
		System.out.println("In m1 method");
	}
	private int i=40;
	public void m2(){
		System.out.println("In m2 method");
	}
    int b=45;
    public void m3(){
    	System.out.println("In m3 method");
    }
    int y=76;
    public void m4(){
    	System.out.println("In m4 method");
    }
    int s=12;
    public void m5(){
    	System.out.println("In m5 method");
    }
}
class Child extends Parent{
	public void m6(){
		System.out.println("In m6 method");
	}
	public void m7(){
		System.out.println("In m7 method");
	}

}
class ChildParentMain{
	public static void main(String[] args) {
		Parent p=new Parent();
		System.out.println(p.a);
	
	p.m1();
	p.m3();
	p.m2();
	Child c=new Child();
	System.out.println(c.a);
	System.out.println(c.i);
	c.m1();
	c.m6();
	c.m2();
}
}