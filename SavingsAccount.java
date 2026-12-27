import java.util.ArrayList;

public class SavingsAccount extends BankAccount
        implements Transaction {

    private ArrayList<String> history = new ArrayList<>();

    public SavingsAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            history.add("Deposited: " + amount);
            System.out.println("Deposit successful");
        } else {
            System.out.println("Invalid amount");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance()) {
            setBalance(getBalance() - amount);
            history.add("Withdrawn: " + amount);
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Invalid amount or insufficient balance");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Account Holder: " + getAccountHolder());
        System.out.println("Balance: " + getBalance());
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions found");
        }

        for (String transaction : history) {
            System.out.println(transaction);
        }
    }
}