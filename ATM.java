// ATM class implements BankOperations interface.
// Contains the core logic of ATM functionalities.
public class ATM implements BankOperations {

    // Verifies if the entered PIN matches the account’s PIN.
    // Throws custom exception on wrong PIN.
    public void verifyPin(Account acc, int enteredPin) throws InvalidPinException {
        if (acc.getPin() != enteredPin) {
            throw new InvalidPinException("Invalid PIN! Access Denied.");
        }
    }

    // Displays the current account balance
    @Override
    public void checkBalance(Account acc) {
        System.out.println("Your Current Balance: ₹" + acc.getBalance());
    }

    // Deposits money into the user's account
    @Override
    public void deposit(Account acc, double amount) {
        acc.deposit(amount);
        System.out.println("₹" + amount + " deposited successfully.");
    }

    // Withdraws money if sufficient balance is available
    @Override
    public void withdraw(Account acc, double amount) throws InsufficientBalanceException {
        if (amount > acc.getBalance()) {
            throw new InsufficientBalanceException("Insufficient Balance!");
        }
        acc.withdraw(amount);
        System.out.println("₹" + amount + " withdrawn successfully.");
    }
}
