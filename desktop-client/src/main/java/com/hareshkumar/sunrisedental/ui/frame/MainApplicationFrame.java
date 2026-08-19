package com.hareshkumar.sunrisedental.ui.frame;

import com.hareshkumar.sunrisedental.ui.navigation.AppRoute;
import com.hareshkumar.sunrisedental.ui.auth.AuthenticationClient;
import com.hareshkumar.sunrisedental.ui.navigation.NavigationController;
import com.hareshkumar.sunrisedental.ui.session.SessionContext;
import com.hareshkumar.sunrisedental.ui.view.AuthenticatedShellPanel;
import com.hareshkumar.sunrisedental.ui.view.HomePanel;
import com.hareshkumar.sunrisedental.ui.view.InitialAdminSetupPanel;
import com.hareshkumar.sunrisedental.ui.view.LoginPanel;
import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public final class MainApplicationFrame extends JFrame {
    public MainApplicationFrame() {
        super("Sunrise Dental Clinic Management System");
        CardLayout layout = new CardLayout();
        JPanel cards = new JPanel(layout);
        SessionContext session = new SessionContext();
        NavigationController navigation = new NavigationController(layout, cards, session);
        AuthenticatedShellPanel shell = new AuthenticatedShellPanel(navigation, session);
        navigation.attachShell(shell);
        cards.add(new HomePanel(navigation), AppRoute.HOME.name());
        cards.add(new InitialAdminSetupPanel(navigation), AppRoute.INITIAL_ADMIN_SETUP.name());
        cards.add(new LoginPanel(navigation, session, new AuthenticationClient()), AppRoute.LOGIN.name());
        cards.add(shell, "AUTHENTICATED");
        setContentPane(cards);
        setMinimumSize(new Dimension(1100, 700));
        setSize(1440, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent event) {
                int decision = JOptionPane.showConfirmDialog(MainApplicationFrame.this,
                        "Close Sunrise Dental Clinic Management System?",
                        "Confirm exit", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                if (decision == JOptionPane.YES_OPTION) dispose();
            }
        });
        navigation.show(AppRoute.HOME);
    }
}
