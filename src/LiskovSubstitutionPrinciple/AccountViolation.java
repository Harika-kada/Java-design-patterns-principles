package LiskovSubstitutionPrinciple;

public class AccountViolation {

	protected double balance;

	public AccountViolation(double balance) {
	this.balance = balance;
	}

	public void deposit(double amount) {
		balance += amount;
	}

	public void withdraw(double amount) {
		if (balance >= amount) {
			balance -= amount;
		} else {
			throw new IllegalArgumentException("Insufficient balance");
		}
	}

	public double getBalance() {
		return balance;
	}

}
