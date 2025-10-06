
import java.util.Scanner;

public class BankSystem {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Try again.");
                sc.next(); continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> adminLogin();
                case 2 -> customerLogin();
                case 3 -> { System.out.println("👋 Goodbye!"); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------------------
    // Admin Login & Menu
    // ---------------------------
    static void adminLogin() {
        System.out.print("Enter Admin Username: ");
        String user = sc.nextLine();
        System.out.print("Enter Admin Password: ");
        String pass = sc.nextLine();

        if (user.equals(DataStore.ADMIN_USER) && pass.equals(DataStore.ADMIN_PASS)) {
            adminMenu();
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View All Accounts");
            System.out.println("2. View Loan Requests");
            System.out.println("3. Approve Loan");
            System.out.println("4. Reject Loan");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1 -> Admin.viewAllAccounts();
                case 2 -> LoanManager.viewLoanRequests();
                case 3 -> { System.out.print("Enter ID: "); LoanManager.approveLoan(sc.nextInt()); }
                case 4 -> { System.out.print("Enter ID: "); LoanManager.rejectLoan(sc.nextInt()); }
                case 5 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------------------
    // Customer Login & Menu
    // ---------------------------
    static void customerLogin() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your PIN: ");
        int pin = sc.nextInt();

        int index = Customer.findCustomer(name, pin);
        if (index == -1) {
            System.out.println("❌ Invalid credentials.");
            return;
        }

        customerMenu(index);
    }

    static void customerMenu(int index) {
        while (true) {
            System.out.println("\n--- Welcome, " + DataStore.names[index] + " ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Apply Loan");
            System.out.println("6. View Loan Status");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1 -> Customer.checkBalance(index);
                case 2 -> { System.out.print("Enter amount: "); Customer.deposit(index, sc.nextInt()); }
                case 3 -> { System.out.print("Enter amount: "); Customer.withdraw(index, sc.nextInt()); }
                case 4 -> { 
                    sc.nextLine();
                    System.out.print("Enter receiver name: ");
                    String receiver = sc.nextLine();
                    System.out.print("Enter amount: ");
                    Customer.transferMoney(index, receiver, sc.nextInt());
                }
                case 5 -> { System.out.print("Enter loan amount: "); LoanManager.applyLoan(index, sc.nextInt()); }
                case 6 -> LoanManager.viewLoanStatus(index);
                case 7 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
