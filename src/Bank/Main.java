package Bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankManager manager = new BankManager();
        int choice;

        do {
            System.out.println("\n=== Bank Management System ===");
            System.out.println("1. Add Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View All Accounts");
            System.out.println("6. Mini Statement");
            System.out.println("7. Add Interest to Savings");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {
                case 1 -> {
                    System.out.print("Enter Account Number: ");
                    String accNum = sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Select Account Type (1.Savings 2.Current): ");
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter initial balance: ");
                    double balance = Double.parseDouble(sc.nextLine());

                    if(type == 1) manager.addAccount(new SavingsAccount(accNum, name, balance));
                    else manager.addAccount(new CurrentAccount(accNum, name, balance));
                }
                case 2 -> {
                    System.out.print("Enter Account Number: ");
                    String accNum = sc.nextLine();
                    BankAccount account = manager.findAccount(accNum);
                    if(account != null) {
                        System.out.print("Enter deposit amount: ");
                        double amount = Double.parseDouble(sc.nextLine());
                        account.deposit(amount);
                    } else System.out.println("Account not found!");
                }
                case 3 -> {
                    System.out.print("Enter Account Number: ");
                    String accNum = sc.nextLine();
                    BankAccount account = manager.findAccount(accNum);
                    if(account != null) {
                        System.out.print("Enter withdrawal amount: ");
                        double amount = Double.parseDouble(sc.nextLine());
                        account.withdraw(amount);
                    } else System.out.println("Account not found!");
                }
                case 4 -> {
                    System.out.print("Enter Your Account Number: ");
                    String fromAcc = sc.nextLine();
                    BankAccount from = manager.findAccount(fromAcc);
                    if(from != null) {
                        System.out.print("Enter Recipient Account Number: ");
                        String toAcc = sc.nextLine();
                        BankAccount to = manager.findAccount(toAcc);
                        if(to != null) {
                            System.out.print("Enter transfer amount: ");
                            double amount = Double.parseDouble(sc.nextLine());
                            from.transfer(to, amount);
                        } else System.out.println("Recipient account not found!");
                    } else System.out.println("Your account not found!");
                }
                case 5 -> manager.viewAccounts();
                case 6 -> {
                    System.out.print("Enter Account Number: ");
                    String accNum = sc.nextLine();
                    BankAccount account = manager.findAccount(accNum);
                    if(account != null) account.printMiniStatement();
                    else System.out.println("Account not found!");
                }
                case 7 -> {
                    System.out.print("Enter Savings Account Number: ");
                    String accNum = sc.nextLine();
                    BankAccount account = manager.findAccount(accNum);
                    if(account != null && account instanceof SavingsAccount) {
                        ((SavingsAccount) account).addInterest();
                    } else System.out.println("Savings account not found!");
                }
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }

        } while(choice != 0);

        sc.close();
    }
}
