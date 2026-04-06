class Book{
	private int book_id;
	private String book_name;
	private double book_price;
	private String book_author;
	public int getBook_Id(){
		return book_id;
	}
	public String getBook_Name(){
		return book_name;
	}
	public void setBook_Name(String book_name){
		this.book_name=book_name;
	}
	public double getBook_Price(){
 		return book_price;
	}
	public void setBook_Price(double book_price){
		this.book_price=book_price;
	}
	public String getBook_Author(){
		return book_author;
	}
}

class Main{
	public static void main(String[] args) {
		Book b=new Book();
		System.out.println(b.getBook_Id());
		Book b1=new Book();
		System.out.println(b1.getBook_Name());
		b1.setBook_Name("half girlfriend");
		Book b2=new Book();
		System.out.println(b2.getBook_Price());
		b2.setBook_Price(23456.9);
		System.out.println(b2.getBook_Price());
		Book b3=new Book();
		System.out.println(b3.getBook_Author());

	}
}