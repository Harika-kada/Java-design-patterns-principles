package OpenClosePrinciple;

public class PaymentProcessorViolation {
	public void processPayment(String paymentType, double amount) {
		if (paymentType.equals("CREDIT_CARD")) {
			// Process credit card payment
			System.out.println("Processing credit card payment of $" + amount);
		} else if (paymentType.equals("PAYPAL")) {
			// Process PayPal payment
			System.out.println("Processing PayPal payment of $" + amount);
		} else if (paymentType.equals("BANK_TRANSFER")) {
			// Process bank transfer
			System.out.println("Processing bank transfer of $" + amount);
		} else {
			throw new IllegalArgumentException("Unknown payment type");
		}
	}
}
