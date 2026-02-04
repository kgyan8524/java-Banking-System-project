import javax.swing.*;
import java.awt.*;

public class CreateAccountPanel extends JPanel {
    private JTextField nameField, usernameField, depositField;
    private JPasswordField passwordField;
    private JLabel messageLabel;
    private BankingApp app;

    public CreateAccountPanel(BankingApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        setBackground(UIHelper.BACKGROUND);

        JPanel form = UIHelper.createCardPanel(350, 500);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Create New Account");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = new JTextField();
        usernameField = new JTextField();
        passwordField = new JPasswordField();
        depositField = new JTextField();
        messageLabel = new JLabel(" ");
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(title);
        form.add(Box.createRigidArea(new Dimension(0, 30)));
        UIHelper.addFormField(form, "Full Name:", nameField);
        UIHelper.addFormField(form, "Username:", usernameField);
        UIHelper.addFormField(form, "Password:", passwordField);
        UIHelper.addFormField(form, "Initial Deposit ($):", depositField);
        form.add(messageLabel);
        form.add(Box.createRigidArea(new Dimension(0, 20)));

        JButton createBtn = UIHelper.createStyledButton("Create Account", UIHelper.PRIMARY, 280, 45);
        JButton backBtn = UIHelper.createStyledButton("Back to Login", new Color(108, 117, 125), 280, 45);

        form.add(createBtn);
        form.add(Box.createRigidArea(new Dimension(0, 10)));
        form.add(backBtn);

        createBtn.addActionListener(e -> handleCreateAccount());
        backBtn.addActionListener(e -> app.showLoginPanel());

        add(UIHelper.centerComponent(form), BorderLayout.CENTER);
    }

    private void handleCreateAccount() {
        try {
            String name = nameField.getText().trim();
            String user = usernameField.getText().trim();
            String pass = new String(passwordField.getPassword()).trim();
            double deposit = Double.parseDouble(depositField.getText());

            if (name.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                messageLabel.setText("All fields required!");
                return;
            }
            if (deposit < 0) {
                messageLabel.setText("Deposit cannot be negative!");
                return;
            }
            if (BankDatabase.usernameExists(user)) {
                JOptionPane.showMessageDialog(this, "Username already exists!\nChoose different username.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                usernameField.setBackground(new Color(255, 240, 240));
                usernameField.requestFocus();
                return;
            }

            Account acc = new Account(name, user, pass, deposit);
            BankDatabase.addAccount(acc);

            JOptionPane.showMessageDialog(this,
                    "Account Created!\nAccount #: " + acc.getAccountNumber() +
                            "\nName: " + name + "\nBalance: $" + deposit, "Success", JOptionPane.INFORMATION_MESSAGE);

            clearFields();
            app.showLoginPanel();

        } catch (NumberFormatException ex) {
            messageLabel.setText("Invalid deposit amount!");
        }
    }

    private void clearFields() {
        nameField.setText("");
        usernameField.setText("");
        usernameField.setBackground(Color.WHITE);
        passwordField.setText("");
        depositField.setText("");
        messageLabel.setText(" ");
    }
}