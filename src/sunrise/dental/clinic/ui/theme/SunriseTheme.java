package sunrise.dental.clinic.ui.theme;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.UIManager;
import javax.swing.border.Border;

public final class SunriseTheme {
    public static final Color SUNRISE = new Color(239, 124, 69);
    public static final Color SUNRISE_DARK = new Color(201, 84, 37);
    public static final Color TEAL = new Color(25, 104, 111);
    public static final Color TEAL_DARK = new Color(17, 63, 70);
    public static final Color IVORY = new Color(255, 250, 242);
    public static final Color SURFACE = Color.WHITE;
    public static final Color PALE_TEAL = new Color(235, 247, 245);
    public static final Color PALE_ORANGE = new Color(255, 241, 230);
    public static final Color TEXT = new Color(28, 51, 56);
    public static final Color MUTED = new Color(100, 121, 124);
    public static final Color BORDER = new Color(218, 228, 227);
    public static final Color SUCCESS = new Color(35, 137, 99);
    public static final Color DANGER = new Color(190, 59, 59);

    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font LABEL = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font HEADING = new Font("Segoe UI", Font.BOLD, 20);

    private SunriseTheme() { }

    public static void install() {
        UIManager.put("Panel.background", IVORY);
        UIManager.put("Label.font", BODY);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.font", LABEL);
        UIManager.put("TextField.font", BODY);
        UIManager.put("PasswordField.font", BODY);
        UIManager.put("ComboBox.font", BODY);
        UIManager.put("Table.font", BODY);
        UIManager.put("Table.rowHeight", 36);
        UIManager.put("Table.gridColor", BORDER);
        UIManager.put("TableHeader.font", LABEL);
        UIManager.put("TableHeader.background", PALE_TEAL);
        UIManager.put("OptionPane.messageFont", BODY);
    }

    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(18, 18, 18, 18));
    }
}
