public class Account {
    private static int counter = 1000;
    private int number;
    private String name, username, password;
    private double balance;

    public Account(String name, String username, String password, double deposit) {
        this.number = ++counter;
        this.name = name;
        this.username = username;
        this.password = password;
        this.balance = deposit;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public double getBalance() { return balance; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getAccountNumber() { return number; }
}