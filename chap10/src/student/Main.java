package student;

public class Main {
	
	public static void main(String[] args) {
		StudentManager manager = new StudentManager();
		
		manager.load();
		manager.print();
		
		manager.addStudent(new Student("강노원",1));
		manager.addStudent(new Student("길현민",1));
		manager.addStudent(new Student("김성수",1));
		
		manager.print();
		
		manager.save();
	}

}
