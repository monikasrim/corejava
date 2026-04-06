class College{
	String col_name;
	String col_loc;
	College(){

	}
	College(String col_name,String col_loc){
		this.col_name=col_name;
		this.col_loc=col_loc;
	}
}
class Student extends College{
	String std_name;
	int std_rollno;
	char std_gender;
	Student(){

	}
	Student(String std_name,int std_rollno,char std_gender,String col_name,String col_loc){
		this.std_name=std_name;
		this.std_rollno=std_rollno;
		this.std_gender=std_gender;
		super.col_name=col_name;
		super.col_loc=col_loc;

	}
public void display(){
	System.out.println("stdname:"+std_name);
	System.out.println("stdrollno:"+std_rollno);
	System.out.println("stdgender:"+std_gender);
	System.out.println("colname:"+col_name);
	System.out.println("colloc:"+col_loc);
}
}
class CollegeStudentDisplay{
	public static void main(String[] args) {
		Student s=new Student("monika",234,'F',"NGP","Coimbatore");
		s.display();

	}
}
