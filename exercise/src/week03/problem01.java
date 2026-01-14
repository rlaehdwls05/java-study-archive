package week03;

import java.util.Scanner;

public class problem01 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        System.out.print("숫자를 입력하십시오: ");
        int input = scanner.nextInt();

        if (input > 0) {
            System.out.println("양수 입니다.");
        } else if (input < 0) {
            System.out.println("음수 입니다.");
        } else {
            System.out.println("0입니다.");
        }

        scanner.close();
    }

}


