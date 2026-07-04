// Custom exception for situations where user attempts to withdraw
// more money than available in their account.
public class InsufficientBalanceException extends Exception {

    // Constructor initializes exception with a custom message
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
