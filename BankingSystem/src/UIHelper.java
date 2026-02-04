import javax.swing.*;
import java.awt.*;

public class UIHelper {
    // Colors
    public static final Color PRIMARY = new Color(0, 114, 206);
    public static final Color BACKGROUND = new Color(245, 247, 250);
    public static final Color CARD = Color.WHITE;
    public static final Color TEXT = new Color(51, 51, 51);
    public static final Color GRAY = new Color(238, 238, 238);
    public static final Color GREEN = new Color(46, 204, 113);

    public static JButton createStyledButton(String text, Color bgColor, int width, int height) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(width, height));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JPanel createCardPanel(int width, int height) {
        JPanel panel = new JPanel();
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GRAY, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        panel.setMaximumSize(new Dimension(width, height));
        return panel;
    }

    public static void addFormField(JPanel parent, String label, JComponent field) {
        parent.add(new JLabel(label));
        parent.add(Box.createRigidArea(new Dimension(0, 5)));
        field.setMaximumSize(new Dimension(280, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        parent.add(field);
        parent.add(Box.createRigidArea(new Dimension(0, 15)));
    }

    public static JPanel centerComponent(JComponent comp) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);
        panel.add(comp);
        return panel;
    }
}