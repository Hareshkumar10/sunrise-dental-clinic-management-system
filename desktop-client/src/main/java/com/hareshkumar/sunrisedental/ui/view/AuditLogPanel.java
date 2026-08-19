package com.hareshkumar.sunrisedental.ui.view;

public final class AuditLogPanel extends FeatureTablePanel {
    public AuditLogPanel() {
        super("Audit log", "Review security-sensitive and business actions.", "Export log",
                new String[]{"Date and time", "User", "Action", "Entity", "Summary"},
                new Object[][]{
                    {"19 Aug 2026 09:15", "Hareshkumar", "LOGIN", "User", "Successful administrator login"},
                    {"19 Aug 2026 09:18", "Tharushi Jayasinghe", "CREATE", "Appointment", "Created APT-2026-001"}
                });
    }
}
