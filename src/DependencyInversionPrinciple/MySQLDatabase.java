package DependencyInversionPrinciple;

public class MySQLDatabase implements Database {

	@Override
	public void saveOrder(String orderDetails) {
		System.out.println("Saving order to MySQL: " + orderDetails);
	}

}
