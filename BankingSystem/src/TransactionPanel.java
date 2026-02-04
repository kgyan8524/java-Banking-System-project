import javax.swing.*;
import java.awt.*;

public class TransactionPanel extends JPanel {
    private JLabel titleLabel, recipientLabel, resultLabel;
    private JTextField amountField, accountField;
    private BankingApp app;
    private int transactionType;

    public TransactionPanel(BankingApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        setBackground(UIHelper.BACKGROUND);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UIHelper.CARD);
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton backBtn = new JButton("← Back");
        backBtn.setForeground(UIHelper.PRIMARY);
        backBtn.setBorderPainted(false);
        backBtn.setBackground(new Color(0, 0, 0, 0));
        backBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        titleLabel = new JLabel("Transaction", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(UIHelper.TEXT);

        header.add(backBtn, BorderLayout.WEST);
        header.add(titleLabel, BorderLayout.CENTER);

        // Form
        JPanel form = UIHelper.createCardPanel(350, 350);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        amountField = new JTextField();
        accountField = new JTextField();
        recipientLabel = new JLabel("Recipient Account Number:");
        recipientLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultLabel = new JLabel(" ");
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        UIHelper.addFormField(form, "Amount ($):", amountField);
        form.add(recipientLabel);
        form.add(Box.createRigidArea(new Dimension(0, 5)));
        accountField.setMaximumSize(new Dimension(280, 40));
        accountField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        accountField.setFont(new Font("Arial", Font.PLAIN, 14));
        form.add(accountField);

        form.add(Box.createRigidArea(new Dimension(0, 30)));
        form.add(resultLabel);
        form.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton confirmBtn = UIHelper.createStyledButton("Confirm", UIHelper.GREEN, 120, 40);
        JButton cancelBtn = UIHelper.createStyledButton("Cancel", new Color(108, 117, 125), 120, 40);
        btnPanel.add(confirmBtn);
        btnPanel.add(cancelBtn);
        form.add(btnPanel);

        // Action listeners
        backBtn.addActionListener(e -> {
            clearFields();
            app.showMainPanel();
        });

        cancelBtn.addActionListener(e -> {
            clearFields();
            app.showMainPanel();
        });

        confirmBtn.addActionListener(e -> processTransaction());

        add(header, BorderLayout.NORTH);
        add(UIHelper.centerComponent(form), BorderLayout.CENTER);
    }

    public void setTransactionType(int type) {
        this.transactionType = type;
        String[] titles = {"Bank Transfer", "Cash Withdrawal", "Deposit"};
        titleLabel.setText(titles[type]);

        if (type == 0) { // Bank Transfer
            recipientLabel.setVisible(true);
            accountField.setVisible(true);
        } else { // Withdrawal or Deposit
            recipientLabel.setVisible(false);
            accountField.setVisible(false);
        }
        clearFields();
    }

    private void processTransaction() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            if (amount <= 0) {
                resultLabel.setText("Amount must be positive!");
                resultLabel.setForeground(Color.RED);
                return;
            }

            Account currentAccount = app.getCurrentAccount();
            String title = titleLabel.getText();

            if (title.equals("Bank Transfer")) {
                int accNum = Integer.parseInt(accountField.getText());
                Account recipient = BankDatabase.getAccountByNumber(accNum);

                if (recipient == null) {
                    resultLabel.setText("Account not found!");
                    resultLabel.setForeground(Color.RED);
                    return;
                }
                if (recipient == currentAccount) {
                    resultLabel.setText("Cannot send to yourself!");
                    resultLabel.setForeground(Color.RED);
                    return;
                }
                if (currentAccount.withdraw(amount)) {
                    recipient.deposit(amount);
                    showReceipt(amount, recipient.getName(), accNum);
                    app.updateMainPanel();
                } else {
                    resultLabel.setText("Insufficient funds!");
                    resultLabel.setForeground(Color.RED);
                }
            } else if (title.equals("Cash Withdrawal")) {
                if (currentAccount.withdraw(amount)) {
                    showReceipt(amount, "Cash Withdrawal", 0);
                    app.updateMainPanel();
                } else {
                    resultLabel.setText("Insufficient funds!");
                    resultLabel.setForeground(Color.RED);
                }
            } else if (title.equals("Deposit")) {
                currentAccount.deposit(amount);
                showReceipt(amount, "Deposit", currentAccount.getAccountNumber());
                app.updateMainPanel();
            }

            clearFields();
            app.showMainPanel();

        } catch (NumberFormatException e) {
            resultLabel.setText("Invalid input!");
            resultLabel.setForeground(Color.RED);
        }
    }

    private void showReceipt(double amount, String recipient, int accNum) {
        ReceiptDialog receipt = new ReceiptDialog(app, amount, recipient, accNum);
        receipt.setVisible(true);
    }

    private void clearFields() {
        amountField.setText("");
        accountField.setText("");
        resultLabel.setText(" ");
    }
}