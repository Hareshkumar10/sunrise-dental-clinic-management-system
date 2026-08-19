package com.hareshkumar.sunrisedental.ui.navigation;

import com.hareshkumar.sunrisedental.domain.RoleCode;
import com.hareshkumar.sunrisedental.ui.session.SessionContext;
import com.hareshkumar.sunrisedental.ui.view.AuthenticatedShellPanel;
import java.awt.CardLayout;
import javax.swing.JPanel;

public final class NavigationController {
    private final CardLayout layout;
    private final JPanel cards;
    private final SessionContext session;
    private AuthenticatedShellPanel shell;

    public NavigationController(CardLayout layout, JPanel cards, SessionContext session) {
        this.layout = layout;
        this.cards = cards;
        this.session = session;
    }

    public void show(AppRoute route) {
        if (requiresAuthentication(route) && !session.isAuthenticated()) {
            layout.show(cards, AppRoute.LOGIN.name());
            return;
        }
        if ((route == AppRoute.USERS || route == AppRoute.AUDIT_LOG)
                && session.role() != RoleCode.ADMIN) {
            show(AppRoute.DASHBOARD);
            return;
        }
        if (route == AppRoute.BILLING && session.role() == RoleCode.DENTIST) {
            show(AppRoute.DASHBOARD);
            return;
        }
        if (requiresAuthentication(route)) {
            shell.showRoute(route);
            layout.show(cards, "AUTHENTICATED");
        } else {
            layout.show(cards, route.name());
        }
    }

    public void attachShell(AuthenticatedShellPanel shell) {
        this.shell = shell;
    }

    public void logout() {
        session.clear();
        show(AppRoute.HOME);
    }

    private boolean requiresAuthentication(AppRoute route) {
        return switch (route) {
            case DASHBOARD, APPOINTMENTS, PATIENTS, BILLING, USERS,
                    REPORTS, AUDIT_LOG, HELP -> true;
            default -> false;
        };
    }
}
