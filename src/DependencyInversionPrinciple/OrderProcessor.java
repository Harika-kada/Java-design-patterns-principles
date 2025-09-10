package DependencyInversionPrinciple;

public class OrderProcessor {

	private Database database; // ✅ Depends on abstraction

	public OrderProcessor(Database database) { // ✅ Dependency Injection
		this.database = database;
	}

	public void processOrder(String orderDetails) {
		database.saveOrder(orderDetails);
	}

}
