package DependencyInversionPrinciple;

public class PostgreSQLDatabase implements Database {

	@Override
	public void saveOrder(String orderDetails) {
		System.out.println("Saving order to PostgreSQL: " + orderDetails);
	}

}
