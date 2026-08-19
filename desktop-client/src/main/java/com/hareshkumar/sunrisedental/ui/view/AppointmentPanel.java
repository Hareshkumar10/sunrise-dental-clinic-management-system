package com.hareshkumar.sunrisedental.ui.view;

public final class AppointmentPanel extends FeatureTablePanel {
    public AppointmentPanel() {
        super("Appointments", "Manage clinic schedules and prevent double bookings.", "New appointment",
                new String[]{"Number", "Patient", "Dentist", "Date and time", "Status"},
                new Object[][]{
                    {"APT-2026-001", "Kavindi Silva", "Dr. Kasun Fernando", "19 Aug 2026 09:00", "Confirmed"},
                    {"APT-2026-002", "Dinuka Fernando", "Dr. Ayesha Perera", "19 Aug 2026 10:30", "Scheduled"}
                });
    }
}
