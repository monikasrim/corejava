class Books{
	public static void sell(String title){
		System.out.println("Sold one copy of title:"+title);
	}
	public static void sell(int quantity,String title){
		System.out.println("Sold"+quantity+"copies of title"+title);
	}
	public static void sell(String title,String author){
		System.out.println("Sold one copy of"+title+"by author"+author);
	}
}
class BooksMain{
	public static void main(String[] args) {
		Books b=new Books();
		Books.sell("verity");
		Books.sell(234,"half girlfriend");
		Books.sell("two states","chetan bhagat");
	}
}