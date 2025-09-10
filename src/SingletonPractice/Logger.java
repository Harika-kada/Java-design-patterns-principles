package SingletonPractice;

public class Logger {
	private static volatile Logger instance; // volatile for safe publish

	private Logger() {
	} // prevent external instantiation

	public static Logger getInstance() {
		if (instance == null) {
			synchronized (Logger.class) {
				if (instance == null)
					instance = new Logger();
			}
		}
		return instance;
	}

	public void log(String msg) {
		System.out.println("[LOG] " + msg);
	}
}
