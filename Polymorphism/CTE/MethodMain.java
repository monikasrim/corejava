class MethodOverloading{
	public static void m1(int a,float b){
		System.out.println("entering something with int and float");
	}
	public static void m1(int a){
		System.out.println("entering something with int alone");
	}
	public static void m1(float f){
		System.out.println("entering something with float");
	}
	public static void m1(float a,int b){
		System.out.println("entering something with float and int");
	}
}
class MethodMain{
	public static void main(String[] args) {
		MethodOverloading m=new MethodOverloading();
		MethodOverloading.m1(12,34.5f);
		MethodOverloading.m1(34);
		MethodOverloading.m1(34.5f);
		MethodOverloading.m1(67.3f,23);
	}
}