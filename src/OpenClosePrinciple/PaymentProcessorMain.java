package OpenClosePrinciple;

public class PaymentProcessorMain {

	public static void main(String[] args) {
		
		PaymentProcessor processor = new PaymentProcessor();
		PaymentMethod creditCard = new CreditCardPayment();
		PaymentMethod paypal = new PayPalPayment();
		PaymentMethod bankTransfer = new BankTransferPayment();
		processor.processPayment(creditCard, 100.0);
		processor.processPayment(paypal, 50.0);
		processor.processPayment(bankTransfer, 200.0);
		// Adding a new payment method doesn't require changing existing code
		PaymentMethod crypto = new CryptoPayment();
		processor.processPayment(crypto, 75.0);

	}

}
