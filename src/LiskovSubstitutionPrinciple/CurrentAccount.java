package LiskovSubstitutionPrinciple;

public class CurrentAccount extends Account {

	private double overdraftLimit;

	public CurrentAccount(double balance, double overdraftLimit) {
		super(balance);
		this.overdraftLimit = overdraftLimit;
	}

	@Override
	public void withdraw(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be positive");
		}
		if (balance - amount < -overdraftLimit) {
			throw new IllegalArgumentException("Exceeds overdraft limit");
		}
		balance -= amount;
	}

}
