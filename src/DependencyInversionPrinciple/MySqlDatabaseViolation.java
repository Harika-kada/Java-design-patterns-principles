package DependencyInversionPrinciple;

public class MySqlDatabaseViolation {
	
	public void saveOrder(String orderDetails) {
		System.out.println("Saving order to MySQL: " + orderDetails);
	}
	
}
