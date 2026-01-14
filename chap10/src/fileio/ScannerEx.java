package fileio;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ScannerEx {

	public static void main(String[] args) {
		
		File file = new File("C:\\temp\\test.txt");
		
//		System.out.println(file.getPath());
//		System.out.println(file.getName());
//		System.out.println(file.exists());
		
		if (!file.exists()) {
			System.out.println("파일이 없습니다.");
			return;
		}
		
		try {
			Scanner scanner = new Scanner(file);
			String name = scanner.next();
			int age = scanner.nextInt();
			
			System.out.println("이름은" + name + "나이는" + age);
			scanner.close();
			
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
//		Scanner scanner = new Scanner(new file("c.temp/test,txt"));

	}

}
