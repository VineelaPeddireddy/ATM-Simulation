import java.util.Scanner;

// Main class containing the user interface for the ATM system.
// Handles account creation, login, and menu-driven operations.
public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // STEP 1: Create multiple user accounts
        System.out.println("===== CREATE ACCOUNTS =====");
        System.out.print("How many accounts do you want to add? ");
        int n = sc.nextInt();
        sc.nextLine();  // consume newline

        // Array to store multiple account objects
        Account[] accounts = new Account[n];

        // Take user input for each account
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Person " + (i + 1) + ":");

            System.out.print("Account Number: ");
            String accNum = sc.nextLine();

            System.out.print("PIN: ");
            int pin = sc.nextInt();

            System.out.print("Opening Balance: ");
            double bal = sc.nextDouble();
            sc.nextLine();

            // Create account object
            accounts[i] = new Account(accNum, pin, bal);
        }

        // ATM object to perform operations
        ATM atm = new ATM();
        System.out.println("\n===== WELCOME TO ATM =====");

        // STEP 2: User login
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        // Search account by account number
        Account acc = null;
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accNum)) {
                acc = a;
                break;
            }
        }

        // If account not found
        if (acc == null) {
            System.out.println("Account not found!");
            sc.close();
            return;
        }

        // STEP 3: PIN Verification & ATM Menu
        try {
            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();
            atm.verifyPin(acc, enteredPin);   // Check PIN

            int choice = 0;

            // Loop until user selects Exit
            do {
                System.out.println("\n----- MENU -----");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                if (choice == 1) {
                    atm.checkBalance(acc);
                }
                else if (choice == 2) {
                    System.out.print("Enter amount to deposit: ");
                    double amt = sc.nextDouble();
                    atm.deposit(acc, amt);
                }
                else if (choice == 3) {
                    System.out.print("Enter amount to withdraw: ");
                    double amt = sc.nextDouble();
                    atm.withdraw(acc, amt);
                }
                else if (choice == 4) {
                    System.out.println("Thank you for using ATM!");
                }
                else {
                    System.out.println("Invalid choice!");
                }

            } while (choice != 4);  // Loop Ends

        } 
        catch (InvalidPinException e) {
            System.out.println(e.getMessage());
        } 
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
