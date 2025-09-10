package StructuralAspectOfCommandPattern;

public class FanHigh implements RichCommand {
	private final Fan fan;
	private int prev;

	FanHigh(Fan fan) {
		this.fan = fan;
	}

	public void execute() {
		prev = fan.getSpeed();
		fan.setSpeed(3);
	}

	public void undo() {
		fan.setSpeed(prev);
	}
}
