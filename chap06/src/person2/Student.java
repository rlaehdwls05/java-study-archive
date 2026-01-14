package person2;

// 학과,학번,성적
public class Student extends Person {
	
	private final String department;
	private final String studentId;
	private double grade;
	
	public Student (String name, String department, String studentId, double grade) {
		super(name);
		this.department = department;
		this.studentId = studentId;
		this.grade = grade;
	}
	
	public void printStudent() {
		this.printPerson();
		System.out.println("학번");
	}

}
