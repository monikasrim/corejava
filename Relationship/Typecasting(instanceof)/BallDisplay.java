class Ball
{
	private double radius;
	Ball(){}
	Ball(double radius){
		this.radius=radius;
	}
	public double getRadius(){
		return radius;
	}
	public void setRadius(float radius){
		this.radius=radius;
	}
}
class BB extends Ball{
String game="Basketball";
}
class Tennis extends Ball{
	String game="Tennis";
}
class Bag{
	Ball slot;
	public void addBall(Ball slot)
	{
		if(this.slot==null){
			this.slot=slot;
			System.out.println("ball added successfully");
		}
		else{
			System.out.println("ball already present");
		}
	}

public void removeBall(){
	if(this.slot!=null){
		this.slot=null;
		System.out.println("Bag removed successfully");
	}
	else{
		System.out.println("bag is empty and ball cannot be removed");
	}
}
public boolean IsEmpty(){
return(this.slot==null);
}
public void showGame(){
if(IsEmpty()){
	System.out.println("Bag is empty you cannot play with any ball");
}
else if(slot instanceof BB){
	BB bb=(BB)slot;
	System.out.println("you can play with"+bb.game);
}
else{
	Tennis tb=(Tennis)slot;
	System.out.println("you can play with"+tb.game);
}
}
}

class BallDisplay{
	public static void main(String[] args) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
Bag b=new Bag();
boolean flag=true;
		while(flag){
		System.out.println();
		System.out.println("1.Add a ball");
		System.out.println("2.Remove a ball");
		System.out.println("3.Check the bag is empty");
		System.out.println("4.Show the game");
		System.out.println("5.Exit");
		int choice=sc.nextInt();
		switch(choice){
		case 1:
			{
				System.out.println("1.Basketball");
				System.out.println("2.Tennisball");
				int ch=sc.nextInt();
				if(ch==1){
					b.addBall(new BB());
				}
				else if(ch==2){
					b.addBall(new Tennis());
				}
				else{
					System.out.println("invalid option");
				}
			}
			break;
		case 2:{
			b.removeBall();
		}break;
	case 3:{
		if(b.IsEmpty()){
			System.out.println("bag is empty");
		}
		else{
			System.out.println("No bag is not empty");
		}break;
	}
	case 4:{
		b.showGame();
	}break;
case 5:{
flag=false;
}break;
default:{
	System.out.println("invalid option");
}
	}
		}
		System.out.println("Thanks for your patience");
		}
	}
