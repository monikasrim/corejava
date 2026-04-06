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
class InstanceDisplay{
	public static void Sample(Demo a){
		if(a instanceof Sample){
			System.out.println("a is of sample type");
			Sample s=(Sample)a;
			s.m4();
			s.m1();
		}
		else{
			System.out.println("a is of display type");
			Display d=(Display)a;
			d.m4();
			d.m2();
		}
	}
	
	public static void main(String[] args) {
		Sample(new Display());
	}
}