// Interface defining the basic operations every ATM must support.
// Demonstrates ABSTRACTION and POLYMORPHISM.
public interface BankOperations {

    // Method to check balance of an account
    void checkBalance(Account acc);

    // Method to deposit amount into an account
    void deposit(Account acc, double amount);

    // Method to withdraw money from an account
    // Throws custom exception if balance is insufficient
    void withdraw(Account acc, double amount) throws InsufficientBalanceException;
}
