// Base Class
class BankAccount {
    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit of " + amount + " successful.");
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Method (To be overridden)
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
        System.out.println("Current Balance: " + balance);
    }

    // Display Account Details
    public void displayAccountDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}

// SavingsAccount Class
class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 1000;

    public SavingsAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
        System.out.println("Savings Account Created for " + accountHolderName);
    }

    // Overriding withdraw method
    @Override
    public void withdraw(double amount) {
        if ((balance - amount) >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful.");
        } else {
            System.out.println("Withdrawal denied. Minimum balance of " + MIN_BALANCE + " required.");
        }
        System.out.println("Current Balance: " + balance);
    }
}

// CheckingAccount Class
class CheckingAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 5000;

    public CheckingAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
        System.out.println("Checking Account Created for " + accountHolderName);
    }

    // Overriding withdraw method
    @Override
    public void withdraw(double amount) {
        if ((balance - amount) >= -OVERDRAFT_LIMIT) {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful.");
        } else {
            System.out.println("Withdrawal denied. Overdraft limit of " + OVERDRAFT_LIMIT + " exceeded.");
        }
        System.out.println("Current Balance: " + balance);
    }
}

// Main Class
public class BankingSystem {
    public static void main(String[] args) {

        BankAccount account;

        // Savings Account
        account = new SavingsAccount("101", "Rahul", 5000);
        account.withdraw(4500);  // Should be denied (min balance rule)
        account.deposit(2000);
        account.withdraw(3000);

        System.out.println("\n----------------------");

        // Checking Account
        account = new CheckingAccount("102", "Anita", 3000);
        account.withdraw(7000);  // Uses overdraft
        account.deposit(2000);
        account.withdraw(2000);
    }
}