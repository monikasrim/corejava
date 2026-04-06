class Sim{
	private long simno=34;
	private String serverprovider;


}
class Mobile{
	sim s;
	public void addSim(Sim s){
		this.s=s;
	}
}
class SimDisplay{
	public static void main(String[] args) {
		
		import java.util.Scanner;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the choice:"+ch);
		switch(ch){
			choice ch:1 
			{
				System.out.println("add sim");
			}
			choice ch:2{
				System.out.println("remove sim");
			}
		}
		Mobile s=new Mobile();
		s.addSim(new Sim());
		System.out.println("sim:"+s.s.simno);
	}
}