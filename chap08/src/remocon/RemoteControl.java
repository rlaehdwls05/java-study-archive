package remocon;

//인터페이스 - 추상메서드와 상수만 가질 수 있다.
public interface RemoteControl {
	
	int MAX_VOLUME = 100;
	int MIN_VOLUME = 0;
	
	void turnOn();
	
	void turnOff();
	
	void setVolume(int volume);

}
