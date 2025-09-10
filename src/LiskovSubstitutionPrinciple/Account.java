package LiskovSubstitutionPrinciple;

public abstract class Account {

	protected double balance;

	public Account(double balance) {
		this.balance = balance;
	}

	public void deposit(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be positive");
		}
		balance += amount;
	}

	public abstract void withdraw(double amount);

	public double getBalance() {
		return balance;
	}

}
