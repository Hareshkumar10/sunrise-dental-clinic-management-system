package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public abstract class BasePanel extends JPanel {
    protected BasePanel() {
        super(new BorderLayout(18, 18));
        setBackground(UiFactory.BACKGROUND);
        setBorder(new EmptyBorder(24, 28, 24, 28));
    }
}
