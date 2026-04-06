
interface Moni{
	void m1();
}
interface Nivi{
	void m2();
}
class Demo{
  public void m3(){
  	System.out.println("Tata tata");
  }
}
class Childclass extends Demo implements Moni,Nivi{
	@Override
	public void m1(){
		System.out.println("welcome to local festive");
	}
	@Override
	public void m2(){
		System.out.println("thankyou nivi");
	}
	
}
class MainInterface{
	public static void main(String[] args) {
		Childclass c=new Childclass();
		c.m1();
		c.m2();
		c.m3();


	}
}