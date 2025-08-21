package Bank;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BankManager {
    private List<BankAccount> accounts;
    private final String ACCOUNTS_FILE = "accounts.txt";

    public BankManager() {
        accounts = new ArrayList<>();
        loadFromFile();
    }

    // Add account
    public void addAccount(BankAccount account) {
        accounts.add(account);
        saveToFile();
        System.out.println("Account added successfully!");
    }

    // Find account by account number
    public BankAccount findAccount(String accNumber) {
        for(BankAccount a : accounts) {
            if(a.getAccountNumber().equalsIgnoreCase(accNumber)) return a;
        }
        return null;
    }

    // View all accounts
    public void viewAccounts() {
        if(accounts.isEmpty()) {
            System.out.println("No accounts found!");
        } else {
            for(BankAccount a : accounts) {
                System.out.println(a);
            }
        }
    }

    // Save accounts to file
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ACCOUNTS_FILE))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    // Load accounts from file
    @SuppressWarnings("unchecked")
	private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ACCOUNTS_FILE))) {
            accounts = (List<BankAccount>) ois.readObject();
        } catch (FileNotFoundException e) {
            // first run, no file exists
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }
}
