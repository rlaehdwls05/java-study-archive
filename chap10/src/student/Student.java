package student;

//이름,나이
public class Student {
	private String name;
	private int age;
	
	public Student(final String name,final int age) {
		this.name = name;
		this.age = age;
	}
	
	public String getName() {
		return this.name;
	}
	
	public int getAge() {
		return this.age;
	}

}
