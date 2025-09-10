package LiskovSubstitutionPrinciple;

public class SavingsAccountViolation extends AccountViolation {

	public SavingsAccountViolation(double balance) {
		super(balance);
	}

	@Override
	public void withdraw(double amount) {
		// Savings account can't go below 0
		if (balance - amount < 0) {
			throw new IllegalArgumentException("Can't withdraw beyond minimum balance");
		}
		balance -= amount;
	}

}
