package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.domain.RoleCode;
import com.hareshkumar.sunrisedental.ui.navigation.AppRoute;
import com.hareshkumar.sunrisedental.ui.navigation.NavigationController;
import com.hareshkumar.sunrisedental.ui.session.SessionContext;
import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public final class AuthenticatedShellPanel extends JPanel {
    private final CardLayout contentLayout = new CardLayout();
    private final JPanel content = new JPanel(contentLayout);
    private final JPanel navigationPanel = new JPanel();
    private final SessionContext session;
    private final NavigationController navigation;

    public AuthenticatedShellPanel(NavigationController navigation, SessionContext session) {
        super(new BorderLayout());
        this.navigation = navigation;
        this.session = session;
        navigationPanel.setBackground(UiFactory.NAVY);
        navigationPanel.setPreferredSize(new Dimension(220, 0));
        navigationPanel.setBorder(BorderFactory.createEmptyBorder(24, 14, 18, 14));
        navigationPanel.setLayout(new javax.swing.BoxLayout(navigationPanel, javax.swing.BoxLayout.Y_AXIS));
        content.add(new DashboardPanel(session), AppRoute.DASHBOARD.name());
        content.add(new AppointmentPanel(), AppRoute.APPOINTMENTS.name());
        content.add(new PatientPanel(session), AppRoute.PATIENTS.name());
        content.add(new BillingPanel(), AppRoute.BILLING.name());
        content.add(new UserManagementPanel(), AppRoute.USERS.name());
        content.add(new ReportsPanel(), AppRoute.REPORTS.name());
        content.add(new AuditLogPanel(), AppRoute.AUDIT_LOG.name());
        content.add(new HelpPanel(), AppRoute.HELP.name());
        add(navigationPanel, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        rebuildMenu();
    }

    public void showRoute(AppRoute route) {
        rebuildMenu();
        contentLayout.show(content, route.name());
    }

    private void rebuildMenu() {
        navigationPanel.removeAll();
        JLabel brand = new JLabel("SUNRISE DENTAL");
        brand.setForeground(Color.WHITE);
        brand.setFont(brand.getFont().deriveFont(Font.BOLD, 17f));
        brand.setBorder(BorderFactory.createEmptyBorder(0, 10, 24, 0));
        navigationPanel.add(brand);
        addRoute("Dashboard", AppRoute.DASHBOARD);
        addRoute("Appointments", AppRoute.APPOINTMENTS);
        addRoute("Patients", AppRoute.PATIENTS);
        if (session.role() != RoleCode.DENTIST) addRoute("Billing", AppRoute.BILLING);
        if (session.role() == RoleCode.ADMIN) addRoute("User management", AppRoute.USERS);
        addRoute("Reports", AppRoute.REPORTS);
        if (session.role() == RoleCode.ADMIN) addRoute("Audit log", AppRoute.AUDIT_LOG);
        addRoute("Help", AppRoute.HELP);
        navigationPanel.add(javax.swing.Box.createVerticalGlue());
        JButton logout = menuButton("Logout");
        logout.addActionListener(event -> navigation.logout());
        navigationPanel.add(logout);
        navigationPanel.revalidate();
        navigationPanel.repaint();
    }

    private void addRoute(String label, AppRoute route) {
        JButton button = menuButton(label);
        button.addActionListener(event -> navigation.show(route));
        navigationPanel.add(button);
    }

    private JButton menuButton(String label) {
        JButton button = new JButton(label);
        button.setForeground(Color.WHITE);
        button.setBackground(UiFactory.NAVY);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        button.setFocusPainted(false);
        return button;
    }
}
