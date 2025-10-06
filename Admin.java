
public class Admin {

    public static void viewAllAccounts() {
        System.out.println("\n--- All Accounts ---");
        System.out.println("ID | Name | Balance");
        System.out.println("---------------------");
        for (int i = 0; i < DataStore.ids.length; i++) {
            System.out.printf("%d | %-6s | $%d%n", DataStore.ids[i], DataStore.names[i], DataStore.balances[i]);
        }
    }
}
