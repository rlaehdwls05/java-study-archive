package point;

public class Point {
	private int x;
	private int y;
	
	public Point() {
		super();
		System.out.println("Point() executed");
	}
	
	public Point (int x, int y) {
		super();
		
		System.out.println("Point(int x, int y) executed");
		this.x = x;
		this.y = y;
	}
	
	public void set(int x, int y) {
		this.x =x;
		this.y=y;
	}
	
	protected void showPoint() {
		System.out.println("("+x+","+y+")");
	}

}
