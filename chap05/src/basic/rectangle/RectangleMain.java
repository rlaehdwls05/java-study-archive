package basic.rectangle;

public class RectangleMain {

	public static void main(String[] args) {
		
		// 스마트폰 객체,
		//면적 구하기
		
		Rectangle phone = new Rectangle();
		phone.name = "스마트폰";
		phone.width = 10;
		phone.height = 16;
		
		System.out.println(phone.name + "의 면적은" + phone.getArea() + "입니다.");
		
		Rectangle phone2 = new Rectangle("셀룰라폰",5,5);
		System.out.println(phone2.name + "의 면적은" + phone2.getArea() + "입니다.");

	}

}
