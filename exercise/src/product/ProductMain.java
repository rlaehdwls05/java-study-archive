package product;

import java.util.Scanner;

public class ProductMain {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		Product[] products = new Product[5];
		
		for (int i=0; i<4; i++) {
			String name = scanner.nextLine();
			String manufacturer = scanner.nextLine();
			int releasedYear = scanner.nextInt();
			String shop = scanner.nextLine();
			int price = scanner.nextInt();
			
			products[i] = new Product(name, manufacturer, releasedYear, shop, price);
			products[i].print();
		}
		
		products[4] = new Product("무선 이어폰",2024);
		products[4].price = 20000;
		
		//for-each문을 활용하여 출력하기
		for (Product product: products) {
			product.print();
			if (product.manufacturer.equals("미상")) {
				System.out.println("제조업체 이름이 미상이네요!!!");
			}
		}
		
		scanner.close();

	}

}
