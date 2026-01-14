package remocon;

public class Main {

	public static void main(String[] args) {
//		RemoteControl remocon = new Television();
		Television tv =new Television();
		tv.turnOn();
		tv.turnOff();
		tv.setVolume(120);

	}

}
