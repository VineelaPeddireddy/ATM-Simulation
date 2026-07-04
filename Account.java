// The Account class represents a user's bank account in the ATM system.
// It stores and manages essential account information securely.
public class Account {

    // Private fields ensure Encapsulation (data hiding).
    private String accountNumber;  // Unique account number for user
    private int pin;               // Secret PIN for authentication
    private double balance;        // Current account balance

    // Constructor initializes the account with number, PIN, and starting balance.
    public Account(String accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // Getter to return account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter to return PIN
    public int getPin() {
        return pin;
    }

    // Getter to return available balance
    public double getBalance() {
        return balance;
    }

    // Deposits an amount into the account
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraws an amount from the account
    public void withdraw(double amount) {
        balance -= amount;
    }
}
