package sunrise.dental.clinic.ui.components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

public final class UIFactory {
    private UIFactory() { }

    public static JButton primaryButton(String text) {
        return button(text, SunriseTheme.SUNRISE, Color.WHITE);
    }

    public static JButton secondaryButton(String text) {
        return button(text, SunriseTheme.PALE_TEAL, SunriseTheme.TEAL_DARK);
    }

    public static JButton button(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setBorder(BorderFactory.createEmptyBorder(11, 18, 11, 18));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        return button;
    }

    public static JTextField textField(String tooltip) {
        JTextField field = new JTextField();
        styleInput(field, tooltip);
        return field;
    }

    public static JPasswordField passwordField(String tooltip) {
        JPasswordField field = new JPasswordField();
        styleInput(field, tooltip);
        return field;
    }

    private static void styleInput(JTextField field, String tooltip) {
        field.setToolTipText(tooltip);
        field.setPreferredSize(new Dimension(320, 42));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SunriseTheme.BORDER),
                BorderFactory.createEmptyBorder(8, 11, 8, 11)));
    }

    public static JPanel pageHeading(String title, String description) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(700, 72));
        JLabel titleLabel = new JLabel("<html><div style='font-size:20px'><b>" + title + "</b></div>"
                + "<div style='color:#64797c;margin-top:6px'>" + description + "</div></html>");
        panel.add(titleLabel);
        return panel;
    }
}
