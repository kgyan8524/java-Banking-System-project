import javax.swing.*;
import java.awt.*;

public class BankingApp extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private Account currentAccount;

    // Panels
    private LoginPanel loginPanel;
    private CreateAccountPanel createAccountPanel;
    private MainBankingPanel mainBankingPanel;
    private TransactionPanel transactionPanel;

    public BankingApp() {
        setTitle("NERB BANK");
        setSize(400, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UIHelper.BACKGROUND);

        // Initialize database
        BankDatabase.initializeDemoAccounts();

        // Create panels
        loginPanel = new LoginPanel(this);
        createAccountPanel = new CreateAccountPanel(this);
        mainBankingPanel = new MainBankingPanel(this);
        transactionPanel = new TransactionPanel(this);

        // Add panels to main panel
        mainPanel.setBackground(UIHelper.BACKGROUND);
        mainPanel.add(loginPanel, "Login");
        mainPanel.add(createAccountPanel, "Create");
        mainPanel.add(mainBankingPanel, "Main");
        mainPanel.add(transactionPanel, "Transaction");

        add(mainPanel);
        showLoginPanel();
    }

    // Navigation methods
    public void showLoginPanel() {
        cardLayout.show(mainPanel, "Login");
    }

    public void showCreateAccountPanel() {
        cardLayout.show(mainPanel, "Create");
    }

    public void showMainPanel() {
        mainBankingPanel.updateDisplay(currentAccount);
        cardLayout.show(mainPanel, "Main");
    }

    public void showTransactionPanel(int type) {
        transactionPanel.setTransactionType(type);
        cardLayout.show(mainPanel, "Transaction");
    }

    public void updateMainPanel() {
        mainBankingPanel.updateDisplay(currentAccount);
    }

    public void logout() {
        currentAccount = null;
        showLoginPanel();
    }

    // Getters and setters
    public Account getCurrentAccount() {
        return currentAccount;
    }

    public void setCurrentAccount(Account account) {
        this.currentAccount = account;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankingApp().setVisible(true));
    }
}