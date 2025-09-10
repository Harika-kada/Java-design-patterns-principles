package SingleResponsibilityPrinciple;

import java.util.Date;
import java.util.List;

public class OrderViolation {

	private String orderId;
	private List<Item> items;
	private Customer customer;
	private Date orderDate;

	// Constructor
	public OrderViolation(String orderId, Customer customer, List<Item> items) {
	this.orderId = orderId;
	this.customer = customer;
	this.items = items;
	this.orderDate = new Date();
	}

	// Business logic
	public double calculateTotal() {
		double total = 0;
		for (Item item : items) {
			total += item.getPrice() * item.getQuantity();
		}
		return total;
	}

	// Payment processing
	public void processPayment(Payment payment) {
		// Validate payment
		if (!payment.isValid()) {
			throw new IllegalArgumentException("Invalid payment");
		}
		// Process payment
		System.out.println("Processing payment of $" + calculateTotal() + " for order " + orderId);
		payment.process();
	}

	// Order persistence
	public void saveOrder() {
		// Database connection and save logic
		System.out.println("Saving order " + orderId + " to database");
	}

	// Notification
	public void sendConfirmationEmail() {
		String message = "Thank you for your order #" + orderId + "\nTotal: $" + calculateTotal();
		EmailService.sendEmail(customer.getEmail(), "Order Confirmation", message);
	}

	// Getters
	public String getOrderId() {
		return orderId;
	}

	public Customer getCustomer() {
		return customer;
	}

	public List<Item> getItems() {
		return items;
	}

	public Date getOrderDate() {
		return orderDate;
	}

}
