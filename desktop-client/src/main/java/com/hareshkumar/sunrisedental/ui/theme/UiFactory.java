package com.hareshkumar.sunrisedental.ui.theme;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public final class UiFactory {
    public static final Color NAVY = new Color(16, 42, 67);
    public static final Color TEAL = new Color(20, 184, 166);
    public static final Color CYAN = new Color(56, 189, 248);
    public static final Color CORAL = new Color(255, 122, 112);
    public static final Color BACKGROUND = new Color(244, 248, 252);
    public static final Color TEXT = new Color(36, 52, 71);

    private UiFactory() {
    }

    public static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 28f));
        label.setForeground(NAVY);
        return label;
    }

    public static JLabel subtitle(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(96, 112, 128));
        label.setFont(label.getFont().deriveFont(14f));
        return label;
    }

    public static JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(TEAL);
        button.setForeground(Color.WHITE);
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(11, 20, 11, 20));
        return button;
    }

    public static JPanel card() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 231, 240)),
                new EmptyBorder(18, 18, 18, 18)));
        return panel;
    }
}
