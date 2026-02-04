import java.util.HashMap;

public class BankDatabase {
    private static final HashMap<String, Account> accounts = new HashMap<>();
    private static final HashMap<Integer, Account> accountsByNumber = new HashMap<>();

    public static void addAccount(Account account) {
        accounts.put(account.getUsername(), account);
        accountsByNumber.put(account.getAccountNumber(), account);
    }

    public static Account getAccountByUsername(String username) {
        return accounts.get(username);
    }

    public static Account getAccountByNumber(int accountNumber) {
        return accountsByNumber.get(accountNumber);
    }

    public static boolean usernameExists(String username) {
        return accounts.containsKey(username);
    }

    public static boolean accountNumberExists(int accountNumber) {
        return accountsByNumber.containsKey(accountNumber);
    }

    // For demo initialization
    public static void initializeDemoAccounts() {
        Account demo1 = new Account("John Doe", "john", "123", 1245);
        Account demo2 = new Account("Albert", "albert", "123", 500);
        addAccount(demo1);
        addAccount(demo2);
    }
}