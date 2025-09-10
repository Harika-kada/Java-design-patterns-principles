package LiskovSubstitutionPrinciple;

public class SavingsAccount extends Account {

	private static final double MINIMUM_BALANCE = 0;

	public SavingsAccount(double balance) {
		super(balance);
	}

	@Override
	public void withdraw(double amount) {
	if (amount <= 0) {
	throw new IllegalArgumentException("Amount must be positive");
	}
	if (balance - amount < MINIMUM_BALANCE) {
	throw new IllegalArgumentException("Can't withdraw beyond minimum balance");
	}
	balance -= amount;
	}

}
