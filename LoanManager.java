
import java.util.Arrays;

public class LoanManager {

    // View all pending loan requests
    public static void viewLoanRequests() {
        boolean found = false;
        System.out.println("\nPending Loan Requests:");
        for (int i = 0; i < DataStore.loanCustomerIds.length; i++) {
            if (DataStore.loanStatus[i].equals("Pending")) {
                found = true;
                int id = DataStore.loanCustomerIds[i];
                String name = "Unknown";
                for (int j = 0; j < DataStore.ids.length; j++) {
                    if (DataStore.ids[j] == id) name = DataStore.names[j];
                }
                System.out.println("Customer ID: " + id + ", Name: " + name + ", Amount: $" + DataStore.loanAmounts[i]);
            }
        }
        if (!found) System.out.println("No pending loans.");
    }

    // Approve a loan
    public static void approveLoan(int customerId) {
        for (int i = 0; i < DataStore.loanCustomerIds.length; i++) {
            if (DataStore.loanCustomerIds[i] == customerId && DataStore.loanStatus[i].equals("Pending")) {
                DataStore.loanStatus[i] = "Approved";
                for (int j = 0; j < DataStore.ids.length; j++) {
                    if (DataStore.ids[j] == customerId) {
                        DataStore.balances[j] += DataStore.loanAmounts[i];
                        System.out.println("✅ Loan approved for " + DataStore.names[j] + " (ID: " + customerId + ")");
                        return;
                    }
                }
            }
        }
        System.out.println("No pending loan found for ID " + customerId);
    }

    // Reject a loan
    public static void rejectLoan(int customerId) {
        for (int i = 0; i < DataStore.loanCustomerIds.length; i++) {
            if (DataStore.loanCustomerIds[i] == customerId && DataStore.loanStatus[i].equals("Pending")) {
                DataStore.loanStatus[i] = "Rejected";
                System.out.println("❌ Loan rejected for Customer ID " + customerId);
                return;
            }
        }
        System.out.println("No pending loan found for ID " + customerId);
    }

    // Customer applies for a new loan
    public static void applyLoan(int index, int amount) {
        if (amount <= 0) {
            System.out.println("Loan amount must be positive.");
            return;
        }

        int newLength = DataStore.loanCustomerIds.length + 1;
        DataStore.loanCustomerIds = Arrays.copyOf(DataStore.loanCustomerIds, newLength);
        DataStore.loanAmounts = Arrays.copyOf(DataStore.loanAmounts, newLength);
        DataStore.loanStatus = Arrays.copyOf(DataStore.loanStatus, newLength);

        DataStore.loanCustomerIds[newLength - 1] = DataStore.ids[index];
        DataStore.loanAmounts[newLength - 1] = amount;
        DataStore.loanStatus[newLength - 1] = "Pending";

        System.out.println("📝 Loan request for $" + amount + " submitted. Status: Pending.");
    }

    // View customer loan status
    public static void viewLoanStatus(int index) {
        int id = DataStore.ids[index];
        boolean found = false;
        System.out.println("\n--- Loan Status for " + DataStore.names[index] + " ---");
        for (int i = 0; i < DataStore.loanCustomerIds.length; i++) {
            if (DataStore.loanCustomerIds[i] == id) {
                found = true;
                System.out.println("Amount: $" + DataStore.loanAmounts[i] + " | Status: " + DataStore.loanStatus[i]);
            }
        }
        if (!found) System.out.println("No loan requests found.");
    }
}
