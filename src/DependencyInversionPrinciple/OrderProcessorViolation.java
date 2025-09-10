package DependencyInversionPrinciple;

public class OrderProcessorViolation {

	private MySqlDatabaseViolation database;

	public OrderProcessorViolation() {
	this.database = new MySqlDatabaseViolation(); //	❌ Tight coupling
	}

	public void processOrder(String orderDetails) {
		database.saveOrder(orderDetails);
	}

}
