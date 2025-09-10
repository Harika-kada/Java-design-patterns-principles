package EventSourcing;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
	final String accountId;
	int balance = 0;
	final List<AccountEvent> changes = new ArrayList<>();

	BankAccount(String accountId) {
		this.accountId = accountId;
	}

	// Command methods (validate → record event)
	void deposit(int amount) {
		if (amount <= 0)
			throw new IllegalArgumentException("amount	must be positive");
		applyChange(new MoneyDeposited(amount));
	}

	void withdraw(int amount) {
		if (amount <= 0)
			throw new IllegalArgumentException("amount	must be positive");
		if (balance - amount < 0)
			throw new IllegalStateException("insufficient funds");
		applyChange(new MoneyWithdrawn(amount));
	}

	private void applyChange(AccountEvent e) {
		e.apply(this); // mutate in-memory state
		changes.add(e); // append to event stream (in real apps: persist to event store)
	}

	// Rehydrate from event stream
	static BankAccount rehydrate(String id, List<AccountEvent> stream) {
		BankAccount acc = new BankAccount(id);
		for (AccountEvent e : stream)
			e.apply(acc);
		return acc;
	}
}
