package person;

public class Main {

	public static void main(String[] args) {
		Person person1 = new Person("홍길동");
		Person person2 = new Student("김학생", "모바일융합공학과","2022");
		Person person3 = new StudentWorker("박과장","모바일융합공학과",);

		person1.printPerson();
		((Student)person2).printStudent();
		((StedentWorker)person3).printStudentWorker();
		
		if (person1.instanceof Person) {
		
		((Student)person1).printStudent();
	}else {
		person1.printPerson();
	}

}
}