import java.util.Scanner;

public class ATM {

    private BankAccount account;

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
    }

    // Check Balance
    public void checkBalance() {

        System.out.println("\n----------------------------------");
        System.out.println("Account Holder : " + account.getAccountHolder());
        System.out.printf("Available Balance : ₹%.2f%n", account.getBalance());
        System.out.println("----------------------------------");
    }

    // Deposit Money
    public void deposit(Scanner scanner) {

        System.out.print("\nEnter Amount to Deposit : ₹");

        double amount = InputValidator.readAmount(scanner);

        if (account.deposit(amount)) {

            System.out.println("\n₹" + String.format("%.2f", amount) + " deposited successfully.");
            System.out.printf("Current Balance : ₹%.2f%n", account.getBalance());

        } else {

            System.out.println("\nTransaction Failed.");
            System.out.println("Please enter a valid amount.");
        }
    }

    // Withdraw Money
    public void withdraw(Scanner scanner) {

        System.out.print("\nEnter Amount to Withdraw : ₹");

        double amount = InputValidator.readAmount(scanner);

        if (amount > account.getBalance()) {

            System.out.println("\nTransaction Failed.");
            System.out.println("Insufficient Balance.");
            System.out.printf("Available Balance : ₹%.2f%n", account.getBalance());

            return;
        }

        if (account.withdraw(amount)) {

            System.out.println("\nPlease collect your cash.");
            System.out.println("₹" + String.format("%.2f", amount) + " withdrawn successfully.");
            System.out.printf("Remaining Balance : ₹%.2f%n", account.getBalance());

        } else {

            System.out.println("\nTransaction Failed.");
            System.out.println("Please enter a valid amount.");
        }
    }
}