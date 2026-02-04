import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class ReceiptDialog extends JDialog {
    public ReceiptDialog(JFrame parent, double amount, String recipient, int accNum) {
        super(parent, "Transaction Receipt", true);
        setSize(350, 500);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(UIHelper.CARD);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(UIHelper.CARD);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel complete = new JLabel("✓ Complete");
        complete.setFont(new Font("Arial", Font.BOLD, 24));
        complete.setForeground(UIHelper.GREEN);
        complete.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel amt = new JLabel("$ " + String.format("%.2f", amount));
        amt.setFont(new Font("Arial", Font.BOLD, 32));
        amt.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(complete);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(amt);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));

        String[] labels = {"Paid To:", "Account Number:", "Transaction Id:", "Date:"};
        String[] values = {
                recipient,
                accNum == 0 ? "N/A" : String.valueOf(accNum),
                generateTransactionId(),
                new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new java.util.Date())
        };

        for (int i = 0; i < labels.length; i++) {
            JPanel row = new JPanel(new BorderLayout());
            row.setBackground(UIHelper.CARD);
            row.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(new Font("Arial", Font.PLAIN, 12));
            lbl.setForeground(Color.GRAY);
            JLabel val = new JLabel(values[i]);
            val.setFont(new Font("Arial", Font.PLAIN, 14));
            val.setHorizontalAlignment(SwingConstants.RIGHT);
            row.add(lbl, BorderLayout.WEST);
            row.add(val, BorderLayout.EAST);
            panel.add(row);
        }

        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        JPanel btns = new JPanel(new FlowLayout());
        JButton done = UIHelper.createStyledButton("Done", UIHelper.PRIMARY, 130, 40);
        JButton share = UIHelper.createStyledButton("Share", new Color(52, 152, 219), 130, 40);
        btns.add(done);
        btns.add(share);
        panel.add(btns);

        done.addActionListener(e -> dispose());
        share.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Receipt shared successfully!"));

        add(panel);
    }

    private String generateTransactionId() {
        Random rand = new Random();
        return String.format("C%d %d %d %d",
                rand.nextInt(90) + 10,
                rand.nextInt(9000) + 1000,
                rand.nextInt(9000) + 1000,
                rand.nextInt(9000) + 1000);
    }
}