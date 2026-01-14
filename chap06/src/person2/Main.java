package person2;

public class Main {

	public static void main(String[] args) {
		Person person1 = new Person("홍길동");
		Person person2 = new Student("김학생", "모바일융합공학과","20221011",4.4);
		Person person3 = new StudentWorker("박과장","모바일융합공학과","20221022",4.4);

		person1.print();
		person2.print();
		person3.print();
}
}