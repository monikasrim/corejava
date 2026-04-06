class Calculator{
	public void add(int a,int b,int c){
		System.out.println("Addition:"+(a+b+c));
	}
	public void sub(int d,int e){
		System.out.println("Substraction:"+(d-e));
	}
	public void mul(int i,int y,int u){
		System.out.println("Multiplication:"+(i*y*u));
	}
	public void div(int w,int f){
		System.out.println("Division:"+(w/f));
	}
}
class CalculatorMain{
	public static void main(String[] args) {
		Calculator c=new Calculator();
		c.add(2,4,5);
		c.sub(90,34);
		c.mul(23,89,67);
		c.div(45,5);
	}
}