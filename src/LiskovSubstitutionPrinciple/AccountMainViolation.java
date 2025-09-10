package LiskovSubstitutionPrinciple;

public class AccountMainViolation {

	public static void processAccount(AccountViolation account) {
		// This method expects to work with any Account
		account.withdraw(100);
		System.out.println("Withdrawal successful. New balance: " + account.getBalance());
	}

	public static void main(String[] args) {
		AccountViolation regular = new AccountViolation(500);
		processAccount(regular); // Works fine
		AccountViolation savings = new SavingsAccountViolation(500);
		processAccount(savings); // Works if amount <= balance
		AccountViolation current = new CurrentAccountViolation(500, 200);
		processAccount(current); // Works even if balance goes negative
		// Problem: The behavior of withdraw() changes in subclasses
		// Code expecting Account behavior might break with subclasses
	}

}
