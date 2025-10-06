
public class Customer {

    public static int findCustomer(String name, int pin) {
        for (int i = 0; i < DataStore.names.length; i++) {
            if (DataStore.names[i].equalsIgnoreCase(name) && DataStore.pins[i] == pin) return i;
        }
        return -1;
    }

    public static void checkBalance(int index) {
        System.out.println("💰 Balance: $" + DataStore.balances[index]);
    }

    public static void deposit(int index, int amount) {
        if (amount > 0) {
            DataStore.balances[index] += amount;
            System.out.println("✅ Deposited $" + amount + ". New Balance: $" + DataStore.balances[index]);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public static void withdraw(int index, int amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (DataStore.balances[index] < amount) {
            System.out.println("❌ Insufficient funds.");
        } else {
            DataStore.balances[index] -= amount;
            System.out.println("✅ Withdrawn $" + amount + ". New Balance: $" + DataStore.balances[index]);
        }
    }

    public static void transferMoney(int senderIndex, String receiverName, int amount) {
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive.");
            return;
        }

        int receiverIndex = -1;
        for (int i = 0; i < DataStore.names.length; i++) {
            if (DataStore.names[i].equalsIgnoreCase(receiverName)) receiverIndex = i;
        }

        if (receiverIndex == -1) {
            System.out.println("Receiver not found.");
        } else if (receiverIndex == senderIndex) {
            System.out.println("Cannot transfer to yourself.");
        } else if (DataStore.balances[senderIndex] >= amount) {
            DataStore.balances[senderIndex] -= amount;
            DataStore.balances[receiverIndex] += amount;
            System.out.println("✅ Transferred $" + amount + " to " + DataStore.names[receiverIndex]);
        } else {
            System.out.println("❌ Insufficient balance.");
        }
    }
}
