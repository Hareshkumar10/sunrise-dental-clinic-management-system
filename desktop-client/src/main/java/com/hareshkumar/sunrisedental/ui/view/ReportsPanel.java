package com.hareshkumar.sunrisedental.ui.view;

public final class ReportsPanel extends FeatureTablePanel {
    public ReportsPanel() {
        super("Reports", "Operational and financial summaries for informed decisions.", "Export report",
                new String[]{"Report", "Period", "Records", "Last generated"},
                new Object[][]{
                    {"Daily appointments", "19 Aug 2026", "12", "Today 09:20"},
                    {"Revenue summary", "August 2026", "48", "Today 09:22"},
                    {"Dentist workload", "This week", "32", "Today 09:24"}
                });
    }
}
