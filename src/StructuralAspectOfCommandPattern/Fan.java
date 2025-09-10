package StructuralAspectOfCommandPattern;

public class Fan {
	private int speed = 0; // 0=off,1=low,2=med,3=high

	public void setSpeed(int s) {
		speed = s;
		System.out.println("Fan speed -> " + speed);
	}

	public int getSpeed() {
		return speed;
	}
}
