package sunrise.dental.clinic.ui.util;

import sunrise.dental.clinic.ui.frame.MainFrame;
import sunrise.dental.clinic.ui.dialog.ConfirmationDialog;

import java.awt.Component;
import java.awt.Container;

import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Common actions for clear, back, delete, and exit buttons. */
public final class UiActions {
    private UiActions() {}

    public static void clearInputs(Container root) {
        for (Component component : root.getComponents()) {
            if (component instanceof JTextField) {
                ((JTextField) component).setText("");
            } else if (component instanceof JTextArea) {
                ((JTextArea) component).setText("");
            } else if (component instanceof JComboBox<?>) {
                ((JComboBox<?>) component).setSelectedIndex(0);
            } else if (component instanceof JTable) {
                ((JTable) component).clearSelection();
            } else if (component instanceof Container) {
                clearInputs((Container) component);
            }
        }
    }

    public static void backToDashboard(Component source) {
        java.awt.Window window = SwingUtilities.getWindowAncestor(source);
        if (window instanceof MainFrame) {
            ((MainFrame) window).showDashboard();
        }
    }

    public static boolean confirm(Component source, String title, String message, String action) {
        java.awt.Window window = SwingUtilities.getWindowAncestor(source);
        ConfirmationDialog dialog =
                new ConfirmationDialog((java.awt.Frame) window, title, message, action);
        dialog.setVisible(true);
        return dialog.isConfirmed();
    }
}
