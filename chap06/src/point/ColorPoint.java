package point;

public class ColorPoint extends Point {
	private String color;
	
//	public ColorPoint() {
//		super();
//		System.out.println("ColorPoint() executed");
//	}
	
	public ColorPoint(String color,int x, int y) {
		super(x, y);
		System.out.println("ColorPoint(String color,int x,int y)");
		this.color = color;
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	
	public void showColorPoint() {
		System.out.println(color);
		this.showPoint();
		
//		System.out.println("("+color+":"+x+","+y+")");
	}
}
