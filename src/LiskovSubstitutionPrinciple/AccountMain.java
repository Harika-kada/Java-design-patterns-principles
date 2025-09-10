package LiskovSubstitutionPrinciple;

public class AccountMain {

	public static void processAccount(Account account) {
		try {
			account.withdraw(100);
			System.out.println("Withdrawal successful. New balance: " + account.getBalance());
		} catch (IllegalArgumentException e) {
			System.out.println("Withdrawal failed: " + e.getMessage());
		}
	}

	public static void main(String[] args) {
		Account regular = new RegularAccount(500);
		processAccount(regular);
		Account savings = new SavingsAccount(500);
		processAccount(savings);
		Account current = new CurrentAccount(500, 200);
		processAccount(current);
		// Now all accounts follow the same contract
		// The preconditions and postconditions are consistent
		// Subclasses don't violate the expectations set by the base class
	}

}
