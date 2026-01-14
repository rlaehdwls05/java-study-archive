package fileio;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderEx {

	public static void main(String[] args) {
		try {
			FileReader reader = new FileReader("C:\temp\test.txt");
			int c;
			while ((c =reader.read()) != -1) {
				System.out.println((char)c);
			}
			reader.close();
			
		}catch (FileNotFoundException e) {
			System.out.println("파일을 읽을 수 없거나/파일이 없습니다");
			
		}catch (IOException e) {
			e.printStackTrace();
		}

	}

}
