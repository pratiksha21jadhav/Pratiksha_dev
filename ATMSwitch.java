
import java.util.Scanner;

public class ATMSwitch {

    static double balance = 10000.00;
    static final int PIN = 1234;
    static final double DAILY_LIMIT = 20000.00;
    static double totalWithdrawn = 0;

    public static boolean checkPin(Scanner sc) {

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter your ATM PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == PIN) {
                System.out.println("PIN Verified Successfully!");
                return true;
            } else {
                attempts--;
                System.out.println("Incorrect PIN!");

                if (attempts > 0) {
                    System.out.println("Attempts remaining: " + attempts);
                }
            }
        }

        System.out.println("Your card is blocked!");
        return false;
    }

    public static void withdraw(Scanner sc) {

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        }
        else if (amount % 100 != 0) {
            System.out.println("Amount must be a multiple of 100.");
        }
        else if (totalWithdrawn + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        }
        else {
            balance = balance - amount;
            totalWithdrawn = totalWithdrawn + amount;

            System.out.println("Please collect your cash.");
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: Rs. " + balance);
        }
    }

    public static void deposit(Scanner sc) {

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Please enter a valid amount.");
        }
        else {
            balance = balance + amount;

            System.out.println("Deposit successful!");
            System.out.println("Updated Balance: Rs. " + balance);
        }
    }

    public static void checkBalance() {

        System.out.println("Available Balance: Rs. " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       WELCOME TO ATM");
        System.out.println("================================");

        if (!checkPin(sc)) {
            sc.close();
            return;
        }

        int choice;

        do {

            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Withdraw Money");
            System.out.println("2. Deposit Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    withdraw(sc);
                    break;

                case 2:
                    deposit(sc);
                    break;

                case 3:
                    checkBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM!");
                    System.out.println("Please collect your card.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
