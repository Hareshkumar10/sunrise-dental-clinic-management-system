package com.hareshkumar.sunrisedental.ui;

import com.formdev.flatlaf.FlatLightLaf;
import com.hareshkumar.sunrisedental.ui.frame.MainApplicationFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class UserInterfaceApplication {
    private UserInterfaceApplication() {
    }

    public static void main(String[] args) {
        FlatLightLaf.setup();
        UIManager.put("Component.arc", 14);
        UIManager.put("Button.arc", 14);
        UIManager.put("TextComponent.arc", 12);
        UIManager.put("ScrollBar.width", 12);
        SwingUtilities.invokeLater(() -> new MainApplicationFrame().setVisible(true));
    }
}
