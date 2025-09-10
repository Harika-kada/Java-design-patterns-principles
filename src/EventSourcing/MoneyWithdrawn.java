package EventSourcing;

public class MoneyWithdrawn extends AccountEvent {
	final int amount;

	MoneyWithdrawn(int amount) {
		this.amount = amount;
	}

	void apply(BankAccount account) {
		account.balance -= amount;
	}
}
