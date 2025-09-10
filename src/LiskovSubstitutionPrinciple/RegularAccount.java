package LiskovSubstitutionPrinciple;

public class RegularAccount extends Account {
	public RegularAccount(double balance) {
		super(balance);
	}

	@Override
	public void withdraw(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be positive");
		}
		if (balance < amount) {
			throw new IllegalArgumentException("Insufficient balance");
		}
		balance -= amount;
	}

}
