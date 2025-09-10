package SingleResponsibilityPrinciple;

import java.util.List;

public class OrderApplication {

	public static void main(String[] args) {

		// Create sample data
		Customer customer = new Customer("john@example.com");
		List<Item> items = List.of(new Item("Laptop", 1, 999.99),
				new Item("Mouse", 2, 24.99));
		// Create order
		Order order = new Order("ORD123", customer, items);
		// Calculate total
		OrderCalculator calculator = new OrderCalculator();
		System.out.println("Order total: $" + calculator.calculateTotal(order));
		// Process payment
		Payment payment = new CreditCardPayment("4111111111111111", "12/25");
		PaymentProcessor paymentProcessor = new PaymentProcessor();
		paymentProcessor.processPayment(order, payment);
		// Save order
		OrderRepository repository = new OrderRepository();
		repository.saveOrder(order);
		// Send confirmation
		OrderNotifier notifier = new OrderNotifier();
		notifier.sendConfirmation(order);
	}

}
