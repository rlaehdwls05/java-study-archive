package reference;

import java.util.Scanner;

public class StringEx {

	public static void main(String[] args) {
		String name1 = "홍길동";
		String name2 = "홍길동";
		
		if (name1 == name2) {
			System.out.println("name1과 name2가 같음");
		} else {
			System.out.println("name1과 name2가 다름");
		}
		
		if (name1.equals(name2)) {
			System.out.println("name1과 name2가의 문자열이 같음");
		}
		
		String name3 = new String("홍길동");
		String name4 = new String("홍길동");
		if (name3 == name4) {
			System.out.println("name3과 name4가 같음");
		} else {
			System.out.println("name3과 name4가 다름");
		}
		
		if (name3.equals(name4)) {
			System.out.println("name3과 name4가의 문자열이 같음");
		}
		
		Scanner scanner = new Scanner(System.in);
		String input = scanner.next();
		
		if (input == "홍길동") {
			System.out.println("입력값이 홍길동입니다.");
		} else if (input == name1) {
			System.out.println("입력값이 name1과 같은 홍길동입니다.");
		} else if (input.equals("홍길동")) {
			System.out.println("입력값은 문자열 홍길동입니다.");
		}


		
		scanner.close();
	

	}

}
