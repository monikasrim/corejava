class Sim{
	private String sim_provider;
	private long sim_number;
	private String sim_type;
	Sim(){

	}
	Sim(String sim_provider,long sim_number,String sim_type){
		this.sim_provider=sim_provider;
		this.sim_number=sim_number;
		this.sim_type=sim_type;
	}
	public String getSim_Provider(){
		return sim_provider;
	}
	public void setSim_Provider(String s){
		this.sim_provider=sim_provider;
		if(sim_provider.equals("Aritel")||sim_provider.equals("JIO")||sim_provider.equals("Vodafone")){
			System.out.println("sim_provider:"+sim_provider);
		}
		else{
			System.out.println("invalid provider");
		}
	}
	public long getSim_Number(){
		return sim_number;
	}
	public void setSim_Number(Long l){
		this.sim_number=sim_number;
		if(sim_number==10)
		{
			System.out.println("sim_number:"+sim_number);
		}
		else{
			System.out.println("invalid number");
		}
	}
	public String getSim_Type(){
		return sim_type;
	}
	public void setSim_Type(String sh){
		this.sim_type=sim_type;
		if(sim_type.equals("5G")||sim_type.equals("4G")){
			System.out.println("sim_type:"+sim_type);
		}
		else{
			System.out.println("invalid simtype");
		}

		
	}
	public void displayDetails(){
		System.out.println("\t\t\t\t Sim provider"+sim_provider);
		System.out.println("\t\t\t\t sim number:"+sim_number);
		System.out.println("\t\t\t\t sim type:"+sim_type);
	}
}
class Main{
	public static void main(String[] args) {
		Sim s1=new Sim("Airtel",9876543231l,"5G");
		Sim s2=new Sim("JIO",8976543214l,"4G");
		Sim s3=new Sim("Vodafone",9876543451l,"5G");
		s1.displayDetails();
		s2.displayDetails();
		s3.displayDetails();
        System.out.println(s1.getSim_Provider());
		s1.setSim_Provider("JIO");
		System.out.println(s1.getSim_Provider());
		
	}
}