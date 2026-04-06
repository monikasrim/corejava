class Book{
	private String bookname="shiddat";
	private double price;
	private String bookauthor;

	public String getBookName(){
		return bookname;
	}
	public double getPrice(){
		return price;
	}
	public String getBookAuthor(){
		return bookauthor;
	}
}
class Bag{
Book b;
public void addBook(Book b){
	this.b=b;
}
}
class BookDisplay{
	public static void main(String[] args) {
		Bag b=new Bag();
		b.addBook(new Book());
		System.out.println("Book name:"+b.b.getBookName());
	}
}