import java.util.Scanner;

public class SimpleBankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;

        while (true) {
            System.out.println("\n===== Simple Banking System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();
                    account = new BankAccount(name, accNum);
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    if (account == null) {
                        System.out.println("Please create an account first!");
                    } else {
                        System.out.print("Enter deposit amount: ");
                        double amount = sc.nextDouble();
                        account.deposit(amount);
                    }
                    break;

                case 3:
                    if (account == null) {
                        System.out.println("Please create an account first!");
                    } else {
                        System.out.print("Enter withdrawal amount: ");
                        double amount = sc.nextDouble();
                        account.withdraw(amount);
                    }
                    break;

                case 4:
                    if (account != null) account.checkBalance();
                    else System.out.println("Please create an account first!");
                    break;

                case 5:
                    if (account != null) account.displayDetails();
                    else System.out.println("Please create an account first!");
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
