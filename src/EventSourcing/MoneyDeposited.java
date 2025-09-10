package EventSourcing;

public class MoneyDeposited extends AccountEvent {
	final int amount;

	MoneyDeposited(int amount) {
		this.amount = amount;
	}

	void apply(BankAccount account) {
		account.balance += amount;
	}
}
