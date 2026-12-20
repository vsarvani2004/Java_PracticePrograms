import java.util.Scanner;
public class ATMMenuSimulator {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);

        int choice;
        double deposit;
        double withdraw;

        System.out.print("Enter initial balance: Rs.");
        double balance = sc1.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid initial balance.");
            sc1.close();
            return;
        }

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc1.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf("Current Balance: Rs.%.2f%n", balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: Rs.");
                    deposit = sc1.nextDouble();

                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Deposit successful.");
                        System.out.printf("Updated Balance: Rs.%.2f%n", balance);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: Rs.");
                    withdraw = sc1.nextDouble();

                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Withdrawal successful.");
                        System.out.printf("Updated Balance: Rs.%.2f%n", balance);
                    } else {
                        System.out.println("Invalid withdrawal amount or insufficient balance.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while (choice != 4);

        sc1.close();
    }
}
