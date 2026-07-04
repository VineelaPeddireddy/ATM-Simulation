// Custom exception to handle cases where the user enters an incorrect PIN.
// Extends Exception class → demonstrates INHERITANCE.
public class InvalidPinException extends Exception {

    // Constructor passes custom message to parent Exception class
    public InvalidPinException(String message) {
        super(message);
    }
}
