abstract class Demo{
	int a=10;
	static char ch='a';
	Demo(){}
	Demo(int a,char ch){}
abstract public void WatchMovie();
abstract public void SleepInMovie();
public void ShoutInMovie(){
	System.out.println("hello monika");
}
public void DanceInMovie(){
	System.out.println("welcome");
}
}
class Sample extends Demo{
	@Override
	public void WatchMovie(){
System.out.println("Wonderful movie");
	}
	@Override
	public void SleepInMovie(){
		System.out.println("Good night");
	}
}
class AbstractMain{
	public static void main(String[] args) {
		// Demo d=new Demo();
		Sample s=new Sample();
		s.WatchMovie();
		s.SleepInMovie();
		Demo d;
		d=new Sample();
		d.WatchMovie();
		d.SleepInMovie();

	}
}