// class Cart{

// }
// class Fruit extends Cart{
// public void m2(){
// 	System.out.println("name:Apple");
// 	System.out.println("price:120");
// }
// }
// class Vegetable extends Cart{
// public void m3(){
// 	System.out.println("name:carrot");
// 	System.out.println("price:40");
// }
// }
// class CartDisplay{
// 	public static void m4(Cart c)
// 	{
// 		if(c instanceof Fruit){
// 			System.out.println("c is of fruit type");
// 			Fruit f=(Fruit)c;
// 			f.m2();
// 		}
// 		else{
// 			System.out.println("c is of Vegetable type");
// 			Vegetable v=(Vegetable)c;
// 			v.m3();
// 		}
// 	}
// 	public static void main(String[] args) {
// 		m4(new Vegetable());
// 	}
// }

class Cart{

}
class Fruit extends Cart{
	String name="apple";
	int price=120;
}
class Vegetable extends Cart{
	String name="carrot";
	int price=40;
}
class CartDisplay{
	public static void display(Cart c){
		if(c instanceof Fruit){
			Fruit f=(Fruit)c;
			System.out.println("Name of the Fruit:"+f.name);
			System.out.println("Price fruit is:"+f.price);
		}
		else{
			Vegetable v=(Vegetable)c;
			System.out.println("Name of the Vegetable is:"+v.name);
			System.out.println("Price of the Vegetable:"+v.price);
		}
	}
	public static void main(String[] args) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
		Cart c=null;
		System.out.println("1.Fruit");
		System.out.println("2.Vegetable");
		int choice=sc.nextInt();
		switch(choice){
		case 1:
			{
				display(new Fruit());

			}
			break;
		case 2:
			{
				display(new Vegetable());
			}
		}
	}
}