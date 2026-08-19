package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.ui.auth.AuthenticationClient;
import com.hareshkumar.sunrisedental.ui.auth.AuthenticationClientException;
import com.hareshkumar.sunrisedental.ui.navigation.AppRoute;
import com.hareshkumar.sunrisedental.ui.navigation.NavigationController;
import com.hareshkumar.sunrisedental.ui.session.SessionContext;
import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import net.miginfocom.swing.MigLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import javax.swing.SwingUtilities;
import java.util.concurrent.CompletionException;

public final class LoginPanel extends BasePanel {
    public LoginPanel(NavigationController navigation, SessionContext session,
                      AuthenticationClient authenticationClient) {
        JPanel form = UiFactory.card();
        form.setLayout(new MigLayout("wrap 2, fillx", "[right][grow,fill]", "[]14[]"));
        form.add(UiFactory.title("Welcome back"), "span 2");
        form.add(UiFactory.subtitle("Sign in with an authorized staff account."), "span 2");
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        JLabel feedback = new JLabel(" ");
        form.add(new JLabel("Username, email or phone")); form.add(username);
        form.add(new JLabel("Password")); form.add(password);
        JButton login = UiFactory.primaryButton("Login");
        login.addActionListener(event -> {
            String identifier = username.getText().trim();
            if (identifier.isBlank() || password.getPassword().length == 0) {
                feedback.setText("Enter your login identifier and password.");
                return;
            }
            login.setEnabled(false);
            login.setText("Signing in...");
            feedback.setText("Connecting securely...");
            authenticationClient.login(identifier, password.getPassword()).whenComplete((result, error) ->
                    SwingUtilities.invokeLater(() -> {
                        login.setEnabled(true);
                        login.setText("Login");
                        if (error != null) {
                            Throwable cause = error instanceof CompletionException ? error.getCause() : error;
                            String message = cause instanceof AuthenticationClientException
                                    ? cause.getMessage()
                                    : "The server is unavailable. Start the backend and try again.";
                            feedback.setText(message);
                            password.setText("");
                            return;
                        }
                        session.signIn(result.userId(), result.displayName(), result.role(), result.accessToken());
                        feedback.setText(" ");
                        navigation.show(AppRoute.DASHBOARD);
                    }));
        });
        password.addActionListener(event -> login.doClick());
        form.add(feedback, "span 2");
        form.add(login, "span 2, right");
        add(form);
    }
}
