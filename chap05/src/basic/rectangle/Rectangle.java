package basic.rectangle;

//width, height
//getArea()
public class Rectangle {
	int width;
	int height;
	String name;

	// 생성자 추가
	// 폭, 높이를 가지는 생성자
	// 매개변수가 없는 생성자

	Rectangle() {

	}

	Rectangle(int w, int h) {
		name = "기본";
		this.height = height;
		this.width = width;
	}

	Rectangle(String name, int width, int height) {
		this.name = name;
		this.width = width;
		this.height = height;
	}

	double getArea() {
		return width * height;
	}

}
