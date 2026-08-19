package com.hareshkumar.sunrisedental.ui.view;

public final class BillingPanel extends FeatureTablePanel {
    public BillingPanel() {
        super("Billing", "Calculate treatment charges and print receipts in Sri Lankan rupees.", "Create bill",
                new String[]{"Bill no.", "Patient", "Total (LKR)", "Paid (LKR)", "Status"},
                new Object[][]{
                    {"INV-2056", "Kavindi Silva", "Rs. 12,500.00", "Rs. 5,000.00", "Partially paid"},
                    {"INV-2057", "Nimal Perera", "Rs. 8,000.00", "Rs. 8,000.00", "Paid"}
                });
    }
}
