public class Utils {

    // Welcome Banner
    public static void printWelcomeBanner() {

        System.out.println();
        System.out.println("==================================================");
        System.out.println("               ATM INTERFACE SYSTEM");
        System.out.println("==================================================");
        System.out.println("           Welcome to Decode Bank ATM");
        System.out.println("==================================================");
    }

    // ATM Menu
    public static void printMenu() {

        System.out.println();
        System.out.println("============== ATM MENU ==============");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.println("======================================");
    }

    // Transaction Success Message
    public static void printSuccess(String message) {

        System.out.println();
        System.out.println("--------------------------------------");
        System.out.println(message);
        System.out.println("--------------------------------------");
    }

    // Transaction Failure Message
    public static void printError(String message) {

        System.out.println();
        System.out.println("--------------------------------------");
        System.out.println("Error : " + message);
        System.out.println("--------------------------------------");
    }

    // Goodbye Message
    public static void printGoodbye() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("   Thank You for Using Decode Bank");
        System.out.println("   Have a Great Day!");
        System.out.println("======================================");
    }
}