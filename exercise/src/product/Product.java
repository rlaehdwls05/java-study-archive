package product;

 // 상품명(name), 제조사명(manufacturer), 출시년도(releasedYear), 판매처(shop), 판매가격(price) 멤버로 구성된다.
public class Product {
	String name;
	String manufacturer;
	int releasedYear;
	String shop;
	int price;
	
	public Product(String name, String manufacturer, int releasedYear, String shop, int price) {
		this.name = name;
		this.manufacturer = manufacturer;
		this.releasedYear = releasedYear;
		this.shop = shop;
		this.price = price;
	}
	
	public Product(String name, int releasedYear) {
		this.name = name;
		this.manufacturer = "미상";
		this.releasedYear = releasedYear;
		this.shop = "미상";
		this.price = 0;
	}
	
	public Product() {
		
	}
	
	public void print() {
		System.out.println(this.name);
		System.out.println(this.manufacturer);
		System.out.println(this.releasedYear);
		System.out.println(this.shop);
		System.out.println(this.price);
	}

}
