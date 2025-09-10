package CircuitBreakerPractice;

import java.time.Duration;
import java.time.Instant;

public class CircuitBreaker {
	enum State {
		CLOSED, OPEN, HALF_OPEN
	}

	private final int failureThreshold;
	private final Duration openTimeout;
	private State state = State.CLOSED;
	private int failureCount = 0;
	private Instant openedAt = null;

	public CircuitBreaker(int failureThreshold, Duration openTimeout) {
		this.failureThreshold = failureThreshold;
		this.openTimeout = openTimeout;
	}

	public synchronized <T> T execute(SupplierWithException<T> supplier) {
		switch (state) {
		case OPEN:
			if (Duration.between(openedAt, Instant.now()).compareTo(openTimeout) >= 0) {
				state = State.HALF_OPEN; // try a probe
			} else {
				throw new RuntimeException("Circuit OPEN. Failing fast.");
			}
			// fallthrough intended
		case HALF_OPEN:
			try {
				T result = supplier.get();
				// probe succeeded → close and reset
				state = State.CLOSED;
				failureCount = 0;
				return result;
			} catch (RuntimeException ex) {
				// probe failed → reopen
				tripOpen();
				throw new RuntimeException("Probe failed; circuit re-opened: " + ex.getMessage(), ex);
			}
		case CLOSED:
		default:
			try {
				T result = supplier.get();
				failureCount = 0; // reset on success
				return result;
			} catch (RuntimeException ex) {
				failureCount++;
				if (failureCount >= failureThreshold) {
					tripOpen();
					throw new RuntimeException("Threshold reached; circuit opened: " + ex.getMessage(), ex);
				}
				throw ex;
			}
		}
	}

	private void tripOpen() {
		state = State.OPEN;
		openedAt = Instant.now();
	}

	public State getState() {
		return state;
	}

	// Functional interface to allow throwing RuntimeException
	interface SupplierWithException<T> {
		T get();
	}
}
