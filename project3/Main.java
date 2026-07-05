import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Utils.printWelcomeBanner();

        System.out.print("Enter Account Holder Name : ");
        String accountHolder = scanner.nextLine();

        System.out.print("Enter Initial Balance : ");
        double initialBalance = InputValidator.readAmount(scanner);

        BankAccount account = new BankAccount(accountHolder, initialBalance);

        ATM atm = new ATM(account);

        boolean running = true;

        while (running) {

            Utils.printMenu();

            int choice = InputValidator.readMenuChoice(scanner);

            switch (choice) {

                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    atm.deposit(scanner);
                    break;

                case 3:
                    atm.withdraw(scanner);
                    break;

                case 4:
                    System.out.println("\nThank you for using our ATM.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }

        scanner.close();
    }
}