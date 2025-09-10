package LiskovSubstitutionPrinciple;

public class CurrentAccountViolation extends AccountViolation {
	private double overdraftLimit;

	public CurrentAccountViolation(double balance, double overdraftLimit) {
		super(balance);
		this.overdraftLimit = overdraftLimit;
	}

	@Override
	public void withdraw(double amount) {
		// Current account can go into overdraft up to limit
		if (balance - amount < -overdraftLimit) {
			throw new IllegalArgumentException("Exceeds overdraft limit");
		}
		balance -= amount;
	}

}
