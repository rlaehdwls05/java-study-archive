package condition;

public class SwitchEx2 {

	public static void main(String[] args) {
		
		//switch에 대한 문자열(string)을 사용(java 7~)
		String answer = "예";
		
		switch (answer) {
		case "예":
			System.out.println("긍정응답!!");
			break;
		case "아니요":
			System.out.println("부정응답!!");
			break;
		default:
			System.out.println("잘못된 응답입니다.");
		}

	}

}
