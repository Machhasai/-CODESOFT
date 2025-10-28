import java.util.Scanner;

// Class 1: Represents the User's Bank Account
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    // Method to deposit amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Successfully deposited $%.2f. Current balance is $%.2f.\n", amount, balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Method to withdraw amount
    public boolean withdraw(double amount) {
        // Validate user input (sufficient balance)
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("Successfully withdrew $%.2f. Current balance is $%.2f.\n", amount, balance);
            return true;
        } else if (amount > balance) {
            System.out.println("Transaction failed: Insufficient balance.");
            return false;
        } else {
            System.out.println("Transaction failed: Withdrawal amount must be positive.");
            return false;
        }
    }
}

// Class 2: Represents the ATM machine and handles the interface
public class ATMInterface {
    private BankAccount account;
    private Scanner scanner;

    public ATMInterface(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    // Design the user interface
    public void displayMenu() {
        System.out.println("\n--- Welcome to the ATM ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
    }

    // Implement methods for each option
    public void run() {
        int choice;
        do {
            displayMenu();

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Consume invalid input
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1, 2, 3, or 4.");
            }
        } while (choice != 4);
    }

    private void checkBalance() {
        // Display appropriate messages
        System.out.printf("Your current account balance is: $%.2f\n", account.getBalance());
    }

    private void deposit() {
        System.out.print("Enter the amount to deposit: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            account.deposit(amount);
        } else {
            System.out.println("Invalid input. Please enter a valid amount.");
            scanner.next(); // Consume invalid input
        }
    }

    private void withdraw() {
        System.out.print("Enter the amount to withdraw: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            account.withdraw(amount);
        } else {
            System.out.println("Invalid input. Please enter a valid amount.");
            scanner.next(); // Consume invalid input
        }
    }

    public static void main(String[] args) {
        // Create a user's bank account with an initial balance
        BankAccount userAccount = new BankAccount(1000.00); // Initial balance of $1000.00
        
        // Connect the ATM class with the user's bank account class
        ATMInterface atm = new ATMInterface(userAccount);
        
        atm.run();
    }
}