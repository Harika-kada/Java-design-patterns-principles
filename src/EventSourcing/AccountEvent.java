package EventSourcing;

import java.util.Date;
import java.util.UUID;

public abstract class AccountEvent {
	final UUID id = UUID.randomUUID();
	final Date occurredOn = new Date();

	abstract void apply(BankAccount account);
}
