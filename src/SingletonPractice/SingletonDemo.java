package SingletonPractice;

public class SingletonDemo {

	public static void main(String[] args) {

		Logger a = Logger.getInstance();
		Logger b = Logger.getInstance();
		a.log("Singleton works");
		System.out.println("Same instance? " + (a == b));

	}

}
