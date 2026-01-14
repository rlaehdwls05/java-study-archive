package array;

import java.util.Scanner;

public class ForEach3 {

	public static void main(String[] args) {
		
//		String[] fruits = { "포도","딸기","샤인머스캣","복숭아","토마토","참외"};
//		
		// length만큼의 과일을 읽어서 배열에 넣고 출력시키시오
		Scanner scanner = new Scanner(System.in);
		
		String[] fruits = new String[6];
		
		for (int i = 0; i < fruits.length; i ++) {
			fruits[i] = scanner.next();
		}
		
		for (String fruit: fruits) {
			System.out.println(fruit);
		}
		
		scanner.close();
		
	}

}
