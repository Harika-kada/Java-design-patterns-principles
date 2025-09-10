package Factory;

public class WindowsCheckbox implements Checkbox {
	@Override
	public void tick() {
		System.out.println("Ticking a Windows checkbox");
	}
}
