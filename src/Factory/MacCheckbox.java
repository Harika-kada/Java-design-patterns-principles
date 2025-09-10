package Factory;

public class MacCheckbox implements Checkbox {
	@Override
	public void tick() {
		System.out.println("Ticking a Mac checkbox");
	}
}
