import java.util.Scanner;

public class InputValidator {

    // Read a valid amount (greater than 0)
    public static double readAmount(Scanner scanner) {

        while (true) {

            try {

                double amount = Double.parseDouble(scanner.nextLine());

                if (amount > 0) {
                    return amount;
                }

                System.out.print("Amount must be greater than 0. Enter again: ");

            } catch (NumberFormatException e) {

                System.out.print("Invalid input. Please enter a valid amount: ");
            }
        }
    }

    // Read menu choice
    public static int readMenuChoice(Scanner scanner) {

        while (true) {

            System.out.print("\nEnter Your Choice: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                if (choice >= 1 && choice <= 4) {
                    return choice;
                }

                System.out.println("Please enter a number between 1 and 4.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter numeric values only.");
            }
        }
    }
}