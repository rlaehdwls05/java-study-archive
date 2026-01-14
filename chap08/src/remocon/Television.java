package remocon;

public class Television implements RemoteControl {

	// [수정 1] 볼륨 값을 저장할 필드(멤버 변수)를 선언해야 합니다.
	private int volume;

	@Override
	public void turnOn() {
		System.out.println("TV를 켭니다.");
	}

	@Override
	public void turnOff() {
		System.out.println("TV를 끕니다.");
	}

	@Override
	public void setVolume(int volume) {
		if(volume> MAX_VOLUME) {
			this.volume = MAX_VOLUME;
		} else if (volume < MIN_VOLUME) {
			this.volume = MIN_VOLUME;
		}
		this.volume = volume; 
	}

}