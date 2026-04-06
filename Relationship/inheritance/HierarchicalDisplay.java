class Demo{
	public void m4(){
	System.out.println("hello");
}
}
class Sample extends Demo{
	public void m1(){
	System.out.println("hii! how are you?");
}
}
class Display extends Demo{
	public void m2(){
	System.out.println("welcome!!");
}
}
class Result extends Demo{
	public void m3(){
	System.out.println("Bye byee...");
}
}
class HierarchicalDisplay{
	public static void main(String[] args) {
		Demo d;
		d=new Sample();//upcasting
		d.m4();
		//d.m1();//cte

		Sample s=(Sample)d;//downcasting
		s.m1();
		s.m4();
		

		d=new Display();
		Display d1=(Display)d;
		d1.m2();
		d1.m4();

	}
	

}