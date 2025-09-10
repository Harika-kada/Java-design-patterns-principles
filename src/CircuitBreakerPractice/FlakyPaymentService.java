package CircuitBreakerPractice;

public class FlakyPaymentService implements ExternalService {
	private int counter = 0;

	public String call() {
		counter++;
		// fail every 3rd call to simulate instability
		if (counter % 3 == 0)
			throw new RuntimeException("Payment gateway timeout");
		return "Payment authorized (txn#" + counter + ")";
	}
}
