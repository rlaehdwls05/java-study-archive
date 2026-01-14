package loop;

import java.util.Scanner;

public class DoWhileEx {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n;
		int sum =0;
		int count = 0;
		
	//	while((n=scanner.nextInt()) > 0) {
	//		sum += n;
	//		count++;
		//}
		
		do {
			n=scanner.nextInt();
			sum += n;
			count++;
			
		} while(n!=9);
		
		System.out.println(sum);
		System.out.println(count-1);
		System.out.println((double)sum/(count -1) );
		
		scanner.close();
		

	}

}
