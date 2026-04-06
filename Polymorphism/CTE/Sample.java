class Demo{
	public static void m1(int a){
		System.out.println("m1() is in demo method");
	}
}
class Sample extends Demo{
	public static void m1(int a){
	System.out.println("m1() method in sample class");
}
public static void main(String[] args) {
	Demo d=new Sample();
	Sample s=(Sample)d;
	d.m1(10);
	s.m1(10);
}
}