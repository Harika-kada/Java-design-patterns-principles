package StructuralAspectOfCommandPattern;

public class FanOff implements RichCommand {
	private final Fan fan;
	private int prev;

	FanOff(Fan fan) {
		this.fan = fan;
	}

	public void execute() {
		prev = fan.getSpeed();
		fan.setSpeed(0);
	}

	public void undo() {
		fan.setSpeed(prev);
	}
}
