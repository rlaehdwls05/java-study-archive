package staticex.book;

public class Book {
	
	static int count;
	
	//책 제목, 저자, 가격
	private String title;
	private String author;
	private int price;
	private boolean outOfPrint;
	
	//생성자 - 모든속성을 초기화하는 
	Book(String title , String author, int price, boolean outOfPrint) {
		this.title = title;
		this.author = author;
		this.price = price;
		this.outOfPrint= outOfPrint;
		
		count = count +1;
	}
	
	
	// 세터, setter
	
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public void setOutOfPrint(boolean outOfPrint) {
		this.outOfPrint = outOfPrint;
		this.price = 0;
	}
	
	public void print() {
		System.out.println("제목:" + this.title);
		System.out.println("저자:" + this.author);
		System.out.println("가격:" + this.price);
		if (this.outOfPrint) {
			System.out.println("절판됨");
		}else {
			System.out.println("가격:"+ this.price);
		}
		
		public void ptintBookCount() {
			System.out.println("책의 개수는" + count + "입니다.");
		}
	}
}
