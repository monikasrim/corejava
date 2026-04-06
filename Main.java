class Book{
	int book_id;
	float book_price;
	String book_author;
	int book_yop;
Book(){

}
Book(int book_id)
{
	this();
	this.book_id=book_id;

}
Book(int book_id,float book_price)
{
	this(book_id);
	this.book_price=book_price;
}
Book(int book_id,float book_price,String book_author)
{
	this(book_id,book_price);
	this.book_author=book_author;
}
Book(int book_id,float book_price,String book_author,int book_yop)
{
	this(book_id,book_price,book_author);
	this.book_yop=book_yop;
}
public void Displaydetails()
{
	System.out.println("book_id:"+book_id);
	System.out.println("book_price:"+book_price);
	System.out.println("book_author:"+book_author);
	System.out.println("book_yop:"+book_yop);
}
}

class Main{
	public static void main(String[] args) {
	

Book b1=new Book();
Book b2=new Book(123);
Book b3=new Book(156,2345.9f);
Book b4=new Book(456,45678.0f,"Chetan bhagat");
Book b5=new Book(234,9876.6f,"Shakespere",2019);
b1.Displaydetails();
b2.Displaydetails();
b3.Displaydetails();
b4.Displaydetails();
b5.Displaydetails();

}
}