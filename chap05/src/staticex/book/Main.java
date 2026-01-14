package staticex.book;

public class Main {

	public static void main(String[] args) {
		
		Book book = new Book("돈의 속성", "김승호", 20000, false);
		book.print();
		book.printBookCount();
		
		Book book2 = new Book("돈의 속성2", "김승호", 20000, false);
		book2.print();
		book2.printBookCount();
		
		Book book3 = new Book("돈의 속성3", "김승호", 20000, false);
		book3.print();
		book3.printBookCount();
		
		System.out.println(Book.count);
		

	}

}