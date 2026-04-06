class Bank{
	private String bankname;
	private float bankroi;
	public String getBankName(){
		return bankname;
	}
	public float getBankroi(){
		return bankroi;
	}
	Bank(){}
	Bank(String bankname,float bankroi){
		this.bankname=bankname;
		this.bankroi=bankroi;
	}
}
class Branch extends Bank{
	private String branchname;
	private String branchloc;
	public String getBranchName(){
		return branchname;
	}
	public String getBranchLoc(){
		return branchloc;
	}
	Branch(){}
	Branch(String bankname,float bankroi,String branch_name,String branchloc)
	{
		super(bankname,bankroi);
		this.branchname=branchname;
		this.branchloc=branchloc;
	}
}
class AccountHolder extends Branch{
	String accholdername;
	long accphonenumber;
	long accnumber;
	AccountHolder(){}
	AccountHolder(String bankname,float bankroi,String branchname,String branchloc,String accholdername,long accphonenumber,long accnumber){
		super(bankname,bankroi,branchname,branchloc);
this.accholdername=accholdername;
this.accphonenumber=accphonenumber;
this.accnumber=accnumber;
	}
	public void display(){
System.out.println("bankname:"+getBankName());
System.out.println("bankroi:"+getBankroi());
System.out.println("branchname:"+getBranchName());
System.out.println("branchloc:"+getBranchLoc());
System.out.println("accholdername:"+accholdername);
System.out.println("accphonenumber:"+accphonenumber);
System.out.println("accnumber:"+accnumber);
	}
}
class DisplayAccount{
	public static void main(String[] args) {
		AccountHolder a=new AccountHolder("Indian bank",87.4f,"bengaluru","tamilnadu","monika",9876543212l,123456l);
		a.display();
	}
}