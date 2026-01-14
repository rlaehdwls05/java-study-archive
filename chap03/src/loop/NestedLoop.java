package loop;

public class NestedLoop {

	public static void main(String[] args) {
		
		// 구구단 출력하기
		for (int i = 1; i < 9; i++) { // 2단~ 9단
			System.out.println();
//			System.out.println(i+"단");
			for (int j = 2; j < 9; j++) {
				System.out.printf("%d * %d = %2d\t",j,i,i * j);
			}
			}

	}

}
