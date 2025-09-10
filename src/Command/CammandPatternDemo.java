package Command;

public class CammandPatternDemo {

	public static void main(String[] args) {
		Light light = new Light();
		RemoteControl remote = new RemoteControl();
		remote.press(new TurnOnLight(light));
		remote.press(new TurnOffLight(light));
		remote.undo(); // undo TurnOff => should turn ON
		remote.undo(); // undo TurnOn => should turn OFF
		remote.undo(); // nothing
	}

}
