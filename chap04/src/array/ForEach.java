package array;

public class ForEach {

	public static void main(String[] args) {
		
		int [] n = { 1,2,3,4,5 };
		
		//합
		int sum = 0;
		for (int k : n) { // k는 n[0], n[1], ..., n[4]로 반복
		System.out.print(k + " "); // 반복되는 k 값 출력
		sum += k;
		}
		System.out.println("합은 " + sum);

		String f[] = { "사과", "배", "바나나", "체리", "딸기", "포도" } ;
		for (String s : f) { // s는 f[0], f[1], ..., f[5]로 반복
		System.out.print(s + " ");
		}
		
		sum = 0;
		for (int i =0;i <numbers.length; , i++)
		// for-each
		
		for (int number : numbers ) {
			System.out.println(number);
		}
		
		sum = 0;
		for (int number : numbers ) {
			sum +=number;
		}
		System.out.println(sum);

	}

}
