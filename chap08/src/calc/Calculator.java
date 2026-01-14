package calc;

//추상클래스 - 객체를 생성할 수 없음
public abstract class Calculator {

	//추상 메서드
	public abstract int add (int a,int b);
	
	//일반 메서드
	public int subtract(int a, int b) {
		return a-b;
	}
	
	//추상메서드
	public abstract double average(int[] a);
}
