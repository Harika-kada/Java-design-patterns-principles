package Command;

public class TurnOffLight implements Command {
	private final Light light;

	public TurnOffLight(Light light) {
		this.light = light;
	}

	public void execute() {
		light.off();
	}

	public void undo() {
		light.on();
	}
}
