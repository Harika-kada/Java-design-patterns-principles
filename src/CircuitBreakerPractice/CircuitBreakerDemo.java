package CircuitBreakerPractice;

import java.time.Duration;

public class CircuitBreakerDemo {

	public static void main(String[] args) throws InterruptedException {
		ExternalService service = new FlakyPaymentService();
		CircuitBreaker cb = new CircuitBreaker(2, Duration.ofSeconds(2));
		for (int i = 0; i < 10; i++) {
			try {
				String res = cb.execute(() -> service.call());
				System.out.println("Call " + i + " OK: " + res + " | State=" + cb.getState());
			} catch (RuntimeException ex) {
				System.out.println("Call " + i + " FAILED: " + ex.getMessage() + " | State=" + cb.getState());
			}
			Thread.sleep(400); // small delay to observe state transitions
		}
		// wait for OPEN timeout to elapse and try again (should go HALF_OPEN → CLOSED
		// on success)
		Thread.sleep(2500);
		try {
			String res = cb.execute(() -> service.call());
			System.out.println("After cool-down: " + res + " | State=" + cb.getState());
		} catch (RuntimeException ex) {
			System.out.println("After cool-down FAILED: " + ex.getMessage() + " | State=" + cb.getState());
		}
	}

}
