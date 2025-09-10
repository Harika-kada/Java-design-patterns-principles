package DependencyInversionPrinciple;

public class OrderMainViolation {

	public static void main(String[] args) {
		OrderProcessorViolation processor = new OrderProcessorViolation();
		processor.processOrder("Order #123");
	}

}
