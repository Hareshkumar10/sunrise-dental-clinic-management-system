package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.domain.RoleCode;
import com.hareshkumar.sunrisedental.ui.navigation.AppRoute;
import com.hareshkumar.sunrisedental.ui.navigation.NavigationController;
import com.hareshkumar.sunrisedental.ui.session.SessionContext;
import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import net.miginfocom.swing.MigLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public final class LoginPanel extends BasePanel {
    public LoginPanel(NavigationController navigation, SessionContext session) {
        JPanel form = UiFactory.card();
        form.setLayout(new MigLayout("wrap 2, fillx", "[right][grow,fill]", "[]14[]"));
        form.add(UiFactory.title("Welcome back"), "span 2");
        form.add(UiFactory.subtitle("Sign in with an authorized staff account."), "span 2");
        JTextField username = new JTextField("hareshkumar");
        JPasswordField password = new JPasswordField();
        JComboBox<RoleCode> role = new JComboBox<>(RoleCode.values());
        form.add(new JLabel("Username")); form.add(username);
        form.add(new JLabel("Password")); form.add(password);
        form.add(new JLabel("Demonstration role")); form.add(role);
        JButton login = UiFactory.primaryButton("Login");
        login.addActionListener(event -> {
            session.signIn(username.getText().isBlank() ? "Authorized user" : username.getText(),
                    (RoleCode) role.getSelectedItem());
            navigation.show(AppRoute.DASHBOARD);
        });
        form.add(login, "span 2, right");
        add(form);
    }
}
