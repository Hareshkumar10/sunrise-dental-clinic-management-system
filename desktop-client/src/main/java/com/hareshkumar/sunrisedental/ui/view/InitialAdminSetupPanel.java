package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.ui.navigation.AppRoute;
import com.hareshkumar.sunrisedental.ui.navigation.NavigationController;
import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import net.miginfocom.swing.MigLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public final class InitialAdminSetupPanel extends BasePanel {
    public InitialAdminSetupPanel(NavigationController navigation) {
        JPanel form = UiFactory.card();
        form.setLayout(new MigLayout("wrap 2, fillx", "[right][grow,fill]", "[]12[]"));
        form.add(UiFactory.title("Initial administrator setup"), "span 2");
        form.add(UiFactory.subtitle("Available only when no administrator account exists."), "span 2");
        JTextField name = new JTextField();
        JTextField username = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField("+94 ");
        JPasswordField password = new JPasswordField();
        form.add(new JLabel("Full name")); form.add(name);
        form.add(new JLabel("Username")); form.add(username);
        form.add(new JLabel("Email")); form.add(email);
        form.add(new JLabel("Phone")); form.add(phone);
        form.add(new JLabel("Password")); form.add(password);
        JButton save = UiFactory.primaryButton("Create administrator");
        save.addActionListener(event -> navigation.show(AppRoute.LOGIN));
        form.add(save, "span 2, right");
        add(form);
    }
}
