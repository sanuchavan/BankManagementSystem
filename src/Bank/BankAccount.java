package Bank;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount implements Serializable {
    
	private static final long serialVersionUID = 1L;
	protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    // Deposit
    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount));
            System.out.println("Deposit successful! New balance: " + balance);
        } else {
            System.out.println("Amount must be positive!");
        }
    }

    // Withdraw (abstract: different for savings/current)
    public abstract void withdraw(double amount);

    // Transfer
    public void transfer(BankAccount toAccount, double amount) {
        if(this.balance >= amount) {
            this.balance -= amount;
            toAccount.balance += amount;
            this.transactions.add(new Transaction("Transfer to " + toAccount.accountNumber, amount));
            toAccount.transactions.add(new Transaction("Transfer from " + this.accountNumber, amount));
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void printMiniStatement() {
        System.out.println("\n--- Mini Statement for " + accountNumber + " ---");
        for(int i = Math.max(0, transactions.size() - 5); i < transactions.size(); i++) {
            System.out.println(transactions.get(i));
        }
        System.out.println("------------------------------");
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }

    @Override
    public String toString() {
        return "AccountNumber: " + accountNumber + ", Holder: " + accountHolder + ", Balance: " + balance;
    }
}
