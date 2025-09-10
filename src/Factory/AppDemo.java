package Factory;

public class AppDemo {

	public static void main(String[] args) {
		// For Windows
		Application winApp = new Application(new WindowsFactory());
		winApp.renderUI();
		// For Mac
		Application macApp = new Application(new MacFactory());
		macApp.renderUI();
	}

}
