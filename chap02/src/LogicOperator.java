
public class LogicOperator {

	public static void main(String[] args) {
		
		System.out.println(3 >= 2);
		System.out.println('a' > 'b');
		
		System.out.println(3 == 2);
		System.out.println(3 != 2);
		
		System.out.println((3 > 2) && (3 > 4));
		System.out.println((3 < 2) || (3 > 4));
		
		//조건 연산자 ?:
		int x = 3, y = 5;
		
		int result = (x > y) ? (x - y) : (y - x);
		System.out.println(result);

	}

}
