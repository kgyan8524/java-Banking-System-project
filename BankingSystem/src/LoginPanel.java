import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;
    private BankingApp app;

    public LoginPanel(BankingApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        setBackground(UIHelper.BACKGROUND);

        // Logo
        JLabel logo = new JLabel("NERB BANK", SwingConstants.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setForeground(UIHelper.PRIMARY);
        logo.setBorder(BorderFactory.createEmptyBorder(50, 0, 30, 0));

        // Form
        JPanel form = UIHelper.createCardPanel(350, 400);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Login to your Account");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField();
        passwordField = new JPasswordField();
        messageLabel = new JLabel(" ");
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(title);
        form.add(Box.createRigidArea(new Dimension(0, 30)));
        UIHelper.addFormField(form, "Username:", usernameField);
        UIHelper.addFormField(form, "Password:", passwordField);
        form.add(messageLabel);
        form.add(Box.createRigidArea(new Dimension(0, 20)));

        JButton loginBtn = UIHelper.createStyledButton("Login", UIHelper.PRIMARY, 280, 45);
        JButton signupBtn = UIHelper.createStyledButton("Sign Up", new Color(52, 152, 219), 280, 45);

        form.add(loginBtn);
        form.add(Box.createRigidArea(new Dimension(0, 10)));
        form.add(signupBtn);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel prompt = new JLabel("Sign up if you have no account");
        prompt.setFont(new Font("Arial", Font.PLAIN, 12));
        prompt.setForeground(Color.GRAY);
        prompt.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(prompt);

        // Action listeners
        loginBtn.addActionListener(e -> handleLogin());
        signupBtn.addActionListener(e -> app.showCreateAccountPanel());

        add(logo, BorderLayout.NORTH);
        add(UIHelper.centerComponent(form), BorderLayout.CENTER);
    }

    private void handleLogin() {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());
        Account account = BankDatabase.getAccountByUsername(user);

        if (account != null && account.getPassword().equals(pass)) {
            app.setCurrentAccount(account);
            app.showMainPanel();
            usernameField.setText("");
            passwordField.setText("");
            messageLabel.setText(" ");
        } else {
            messageLabel.setText("Invalid username or password!");
            messageLabel.setForeground(Color.RED);
        }
    }
}