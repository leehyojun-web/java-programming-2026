package remocon;

public class Television implements VolumeRemoteControl {

	@Override
	public void turnOn() {
		System.out.println("TV를 켭니다.");
	}

	@Override
	public void turnOff() {
		System.out.println("TV를 끕니다.");
	}

	@Override
	public void setvolume(int volume) {
		System.out.println("볼륨을 " + volume + "로 조정합니다.");
	}

}
