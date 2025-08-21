package Bank;
public class CurrentAccount extends BankAccount {
    
	private static final long serialVersionUID = 1L;
	private static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(String accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if(amount > 0 && balance + OVERDRAFT_LIMIT >= amount) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount));
            System.out.println("Withdrawal successful! New balance: " + balance);
        } else {
            System.out.println("Exceeded overdraft limit or invalid amount!");
        }
    }
}
