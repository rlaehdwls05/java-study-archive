package basic.book;

public class Book {
	
	//책 제목, 저자, 가격
	String title;
	String author;
	int price;
	
	Book(String title, String author , int price) {
		System.out.println("Book 생성자가 호출됨");
		this.title = title;
		this.author = author;
		this.price = price;
	}
	
	Book(String title) {
//		this.title = title;
//		author = "작자미상";
//		price = 10000;
		this(title, "작자미상",10000);
		System.out.println("Book 생성자가 호출됨");
	}
	
	Book(){
//		this("제목모름","작자미상",10000);
		this("제목모름");
	}
	// 책 정보를 출력하는 print() 메소드
	
	void print () {
		System.out.println("책제목:"+this.title);
		System.out.println("저자명:"+this.author);
		System.out.println("책가격:"+this.price);
	}

}
