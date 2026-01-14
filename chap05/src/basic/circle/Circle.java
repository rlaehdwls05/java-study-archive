package basic.circle;

public class Circle {
	
	//필드,멤버 변수
	int radius;
	String name;
	
//	//기본 생성자(default constructor)
//	//생성자가 하나도 없으면 자동으로 만들어
//	Circle() {
//		
//	}
	
	//생성자
	Circle(String name, int radius) {
		this.name = name;
		this.radius =radius;
	}
	
	Circle(String name) { //오버로딩(overloading)
		this.name = name;
		this.radius = 10;
	}
	
	Circle(int radius) {
		name = "기본";
		this.radius = radius;
	}
	
	Circle() {
		name = "기본";
		radius = 10;
	}
	
	//메소드(method),멤버 함수
	double getArea() {
		return 3.14 * this.radius * this.radius;
		
		
	}
	

}
