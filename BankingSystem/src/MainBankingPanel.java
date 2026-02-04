import javax.swing.*;
import java.awt.*;

public class MainBankingPanel extends JPanel {
    private JLabel balanceLabel, welcomeLabel;
    private BankingApp app;

    public MainBankingPanel(BankingApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        setBackground(UIHelper.BACKGROUND);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UIHelper.CARD);
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel logo = new JLabel("NERB BANK");
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(UIHelper.PRIMARY);

        welcomeLabel = new JLabel("Welcome, User");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        welcomeLabel.setForeground(Color.GRAY);

        header.add(logo, BorderLayout.WEST);
        header.add(welcomeLabel, BorderLayout.EAST);

        // Balance panel
        JPanel balancePanel = new JPanel();
        balancePanel.setLayout(new BoxLayout(balancePanel, BoxLayout.Y_AXIS));
        balancePanel.setBackground(UIHelper.CARD);
        balancePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.GRAY, 1),
                BorderFactory.createEmptyBorder(30, 20, 30, 20)
        ));

        JLabel balanceTitle = new JLabel("Current Balance");
        balanceTitle.setFont(new Font("Arial", Font.PLAIN, 14));
        balanceTitle.setForeground(Color.GRAY);
        balanceTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        balanceLabel = new JLabel("$ 0");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 36));
        balanceLabel.setForeground(UIHelper.TEXT);
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        balancePanel.add(balanceTitle);
        balancePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        balancePanel.add(balanceLabel);

        // Menu buttons
        String[] buttons = {"Bank Transfer", "Cash Withdrawal", "Deposit"};
        JPanel btnPanel = new JPanel(new GridLayout(buttons.length, 1, 0, 10));
        btnPanel.setBackground(UIHelper.BACKGROUND);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        for (int i = 0; i < buttons.length; i++) {
            JButton btn = createMenuButton(buttons[i]);
            final int index = i;
            btn.addActionListener(e -> app.showTransactionPanel(index));
            btnPanel.add(btn);
        }

        // Logout button
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(UIHelper.BACKGROUND);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 40, 20));

        JButton logoutBtn = UIHelper.createStyledButton("Logout", new Color(220, 53, 69), 120, 45);
        logoutBtn.addActionListener(e -> app.logout());
        bottomPanel.add(logoutBtn);

        // Create a container for center content
        JPanel centerContainer = new JPanel(new BorderLayout());
        centerContainer.setBackground(UIHelper.BACKGROUND);
        centerContainer.add(balancePanel, BorderLayout.NORTH);
        centerContainer.add(btnPanel, BorderLayout.CENTER);
        centerContainer.add(bottomPanel, BorderLayout.SOUTH);

        // Add all panels
        add(header, BorderLayout.NORTH);
        add(centerContainer, BorderLayout.CENTER);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(UIHelper.CARD);
        button.setForeground(UIHelper.TEXT);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.GRAY, 1),
                BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public void updateDisplay(Account account) {
        if (account != null) {
            balanceLabel.setText("$ " + String.format("%.0f", account.getBalance()));
            welcomeLabel.setText("Welcome, " + account.getName());
        }
    }
}