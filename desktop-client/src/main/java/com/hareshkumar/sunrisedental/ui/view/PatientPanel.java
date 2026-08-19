package com.hareshkumar.sunrisedental.ui.view;

public final class PatientPanel extends FeatureTablePanel {
    public PatientPanel() {
        super("Patients", "Maintain accurate patient and contact information.", "Register patient",
                new String[]{"Patient no.", "Name", "Phone", "City", "Status"},
                new Object[][]{
                    {"P000121", "Kavindi Silva", "+94 77 123 4567", "Colombo 03", "Active"},
                    {"P000122", "Nimal Perera", "+94 71 456 7890", "Nugegoda", "Active"}
                });
    }
}
