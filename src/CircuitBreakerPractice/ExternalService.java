package CircuitBreakerPractice;

public interface ExternalService {
	String call() throws RuntimeException;
}
