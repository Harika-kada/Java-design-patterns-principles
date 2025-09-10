package DependencyInversionPrinciple;

public class OrderMain {

	public static void main(String[] args) {

		// Can easily switch between databases
		Database mySqlDb = new MySQLDatabase();
		OrderProcessor processor1 = new OrderProcessor(mySqlDb);
		processor1.processOrder("Order #123");
		Database postgreSqlDb = new PostgreSQLDatabase();
		OrderProcessor processor2 = new OrderProcessor(postgreSqlDb);
		processor2.processOrder("Order #456");

	}

}
