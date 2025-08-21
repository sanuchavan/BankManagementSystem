package Bank;

public class SavingsAccount extends BankAccount {
    
	private static final long serialVersionUID = 1L;
	private static final double INTEREST_RATE = 0.03; // 3% yearly

    public SavingsAccount(String accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if(amount > 0 && balance >= amount) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount));
            System.out.println("Withdrawal successful! New balance: " + balance);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void addInterest() {
        double interest = balance * INTEREST_RATE;
        balance += interest;
        transactions.add(new Transaction("Interest", interest));
        System.out.println("Interest added: " + interest);
    }
}
