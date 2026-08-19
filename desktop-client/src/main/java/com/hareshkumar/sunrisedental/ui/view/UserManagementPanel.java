package com.hareshkumar.sunrisedental.ui.view;

public final class UserManagementPanel extends FeatureTablePanel {
    public UserManagementPanel() {
        super("User management", "Administrator-controlled staff and optional dentist accounts.", "Create user",
                new String[]{"Staff no.", "Name", "Role", "Phone", "Status"},
                new Object[][]{
                    {"ADM-001", "Hareshkumar", "Administrator", "+94 77 000 0001", "Active"},
                    {"DEN-001", "Dr. Kasun Fernando", "Dentist", "+94 77 000 0002", "Active"},
                    {"REC-001", "Tharushi Jayasinghe", "Receptionist", "+94 77 000 0003", "Active"}
                });
    }
}
